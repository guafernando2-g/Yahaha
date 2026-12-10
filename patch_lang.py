#!/usr/bin/env python3
"""Hook Lang.t(es, en) so Indonesian strings (rxnyzv.modmenu.IdLang) are used when enabled.

usage: patch_lang.py <decoded_dir>
"""
import re
import sys
from pathlib import Path

CLS = "io/github/octopath2recomp/Lang"
METHOD_RE = re.compile(r"^\.method\s+.*\bt\(Ljava/lang/String;Ljava/lang/String;\)Ljava/lang/String;\s*$")
INJECT = (
    "    invoke-static {p1}, Lrxnyzv/modmenu/IdLang;->tr(Ljava/lang/String;)Ljava/lang/String;\n"
    "    move-result-object v0\n"
    "    if-eqz v0, :rxnyzv_id_skip\n"
    "    return-object v0\n"
    "    :rxnyzv_id_skip\n"
)


def main() -> int:
    if len(sys.argv) < 2:
        print(__doc__)
        return 2
    root = Path(sys.argv[1])
    matches = sorted(root.glob(f"smali*/{CLS}.smali"))
    if not matches:
        print(f"ERROR: {CLS}.smali not found")
        return 1
    path = matches[0]
    text = path.read_text(encoding="utf-8")
    if "Lrxnyzv/modmenu/IdLang;" in text:
        print(f"already patched: {path}")
        return 0
    lines = text.splitlines(keepends=True)
    start = next((i for i, l in enumerate(lines) if METHOD_RE.match(l.rstrip("\n"))), None)
    if start is None:
        print("ERROR: Lang.t(String,String) not found. Methods:")
        for l in lines:
            if l.startswith(".method"):
                print("  ", l.strip())
        return 1
    if "static" not in lines[start]:
        print("ERROR: Lang.t is not static, refusing to patch")
        return 1
    end = next((i for i in range(start, len(lines)) if lines[i].startswith(".end method")), len(lines))
    i = start + 1
    locals_n = None
    while i < end and (lines[i].strip() == "" or lines[i].lstrip().startswith(".")):
        m = re.match(r"\s*\.locals\s+(\d+)", lines[i])
        if m:
            locals_n = int(m.group(1))
        i += 1
    if locals_n is None or locals_n < 1:
        print(f"ERROR: .locals={locals_n}, need >= 1")
        return 1
    lines.insert(i, INJECT)
    path.write_text("".join(lines), encoding="utf-8")
    print(f"patched {path} (line {i + 1})")
    return 0


if __name__ == "__main__":
    sys.exit(main())
