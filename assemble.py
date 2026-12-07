#!/usr/bin/env python3
"""Build the final (unsigned) APK without touching anything but the dex files.

Everything (resources, manifest, native libs) is copied byte-for-byte from the
original APK. The original classes*.dex are replaced by the patched dex coming
out of apktool, and the ModMenu dex is added as the next classesN.dex.
Old META-INF signature files are dropped.

usage: assemble.py <original.apk> <apktool_built.apk> <modmenu.dex> <out.apk>
"""
import re
import sys
import zipfile

DEX_RE = re.compile(r"^classes(\d*)\.dex$")
SIG_RE = re.compile(r"^META-INF/[^/]+\.(SF|RSA|DSA|EC)$|^META-INF/MANIFEST\.MF$", re.I)


def main() -> int:
    if len(sys.argv) != 5:
        print(__doc__)
        return 2
    orig_path, built_path, mod_dex, out_path = sys.argv[1:]

    with zipfile.ZipFile(built_path) as built:
        new_dex = {n: built.read(n) for n in built.namelist() if DEX_RE.match(n)}
    if "classes.dex" not in new_dex:
        print("ERROR: apktool output has no classes.dex")
        return 1

    with open(mod_dex, "rb") as f:
        mod_bytes = f.read()

    with zipfile.ZipFile(orig_path) as zin, zipfile.ZipFile(out_path, "w") as zout:
        used = set()
        for zi in zin.infolist():
            name = zi.filename
            if SIG_RE.match(name) or zi.is_dir():
                continue
            if DEX_RE.match(name):
                if name not in new_dex:
                    print(f"ERROR: {name} missing from apktool output")
                    return 1
                data = new_dex[name]
            else:
                data = zin.read(name)
            ni = zipfile.ZipInfo(name, zi.date_time)
            ni.compress_type = zi.compress_type
            ni.external_attr = zi.external_attr
            zout.writestr(ni, data)
            used.add(name)

        idx = 2
        while f"classes{idx}.dex" in used:
            idx += 1
        mod_name = f"classes{idx}.dex"
        ni = zipfile.ZipInfo(mod_name, (2026, 1, 1, 0, 0, 0))
        ni.compress_type = zipfile.ZIP_DEFLATED
        zout.writestr(ni, mod_bytes)
        print(f"added {mod_name} ({len(mod_bytes)} bytes), replaced {sorted(new_dex)}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
