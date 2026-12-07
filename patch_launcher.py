#!/usr/bin/env python3
"""Inject ModMenu.install(this) into Launcher.onCreate of an apktool-decoded APK.

usage: patch_launcher.py <decoded_dir> [launcher/class/path]
"""
import re
import sys
from pathlib import Path

DEFAULT_CLASS = "io/github/octopath2recomp/Launcher"
INJECT = "    invoke-static {p0}, Lrxnyzv/modmenu/ModMenu;->install(Landroid/app/Activity;)V\n"

METHOD_RE = re.compile(r"^\.method\s+.*\bonCreate\(Landroid/os/Bundle;\)V\s*$")
SUPER_RE = re.compile(r"^\s*invoke-super\s+\{p0,\s*p1\},\s*L[^;]+;->onCreate\(Landroid/os/Bundle;\)V\s*$")


def main() -> int:
    if len(sys.argv) < 2:
        print(__doc__)
        return 2
    root = Path(sys.argv[1])
    cls = sys.argv[2] if len(sys.argv) > 2 else DEFAULT_CLASS

    matches = sorted(root.glob(f"smali*/{cls}.smali"))
    if not matches:
        print(f"ERROR: {cls}.smali not found under {root}")
        return 1
    path = matches[0]
    text = path.read_text(encoding="utf-8")
    if "Lrxnyzv/modmenu/ModMenu;" in text:
        print(f"already patched: {path}")
        return 0

    lines = text.splitlines(keepends=True)
    start = next((i for i, l in enumerate(lines) if METHOD_RE.match(l.rstrip("\n"))), None)
    if start is None:
        methods = [l.strip() for l in lines if l.startswith(".method")]
        print(f"ERROR: no onCreate(Bundle) in {path}. Methods found:")
        for m in methods:
            print("  ", m)
        return 1
    end = next((i for i in range(start, len(lines)) if lines[i].startswith(".end method")), len(lines))

    insert_at = None
    for i in range(start + 1, end):
        if SUPER_RE.match(lines[i].rstrip("\n")):
            insert_at = i + 1
            break

    if insert_at is None:
        # no super call found: put it before the first real instruction
        i = start + 1
        while i < end and (lines[i].strip() == "" or lines[i].lstrip().startswith(".")):
            i += 1
        insert_at = i
        print("WARNING: super.onCreate call not found, injecting before first instruction")

    lines.insert(insert_at, INJECT)
    path.write_text("".join(lines), encoding="utf-8")
    print(f"patched {path} (line {insert_at + 1})")
    return 0


if __name__ == "__main__":
    sys.exit(main())
