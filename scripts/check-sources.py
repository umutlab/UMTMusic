"""Parse repository data files and Python sources without executing them."""
import ast
import json
import plistlib
import subprocess
import tomllib
from collections import Counter
from pathlib import Path
from xml.etree import ElementTree


def paths(*args):
    raw = subprocess.check_output(["git", "ls-files", "-z", *args])
    return {Path(p) for p in raw.decode().split("\0") if p}


files = paths("--recurse-submodules") | paths("--others", "--exclude-standard")
counts = Counter()
errors = []
for path in sorted(files):
    suffix = path.suffix
    try:
        if suffix == ".py":
            ast.parse(path.read_bytes(), filename=str(path))
        elif suffix in {".xml", ".svg", ".xcscheme", ".xcworkspacedata"}:
            ElementTree.parse(path)
        elif suffix in {".json", ".resolved"}:
            json.loads(path.read_bytes())
        elif suffix == ".toml":
            tomllib.loads(path.read_text(encoding="utf-8"))
        elif suffix == ".plist":
            plistlib.loads(path.read_bytes())
        else:
            continue
        counts[suffix] += 1
    except (ValueError, SyntaxError, OSError, plistlib.InvalidFileException) as exc:
        errors.append(f"{path}: {exc}")
print(dict(counts))
if errors:
    raise SystemExit("\n".join(errors))
