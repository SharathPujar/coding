#!/usr/bin/env python3
"""Mirror the Confluence 'coding' space page tree into Java packages.

For every page: create a package (package-info.java) and a PascalCase .md file
holding the page body. Folders get a package only. Existing md files are kept
unless --force is given.  Requires the `twg` CLI to be authenticated.

Usage: python3 scripts/sync_confluence.py [--force]
"""
import os
import re
import subprocess
import sys
import tempfile

SPACE = "coding"
ROOT_TITLE = "Coding"  # space home page; maps to the base package itself
BASE_PKG = "com.example.coding"
SRC = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "src", "main", "java")
FORCE = "--force" in sys.argv
LINE = re.compile(r"^([\s│]*)(?:[├└]── )?(.+?)\s{2}\[(\w+)\]\s{2}(\d+)\s{2}\w+\s*$")


def run(*args):
    return subprocess.run(["twg", *args], capture_output=True, text=True, check=True).stdout


def pkg_name(title):
    return re.sub(r"[^a-z0-9]", "", title.lower())


def file_name(title):
    return "".join(w[:1].upper() + w[1:] for w in re.findall(r"[A-Za-z0-9]+", title)) + ".md"


def convert(body):
    out = []
    for l in body.split("\n"):
        m = re.match(r"> \[!EXPAND\] (.*)", l)
        if m:
            out.append("#### " + m.group(1))
            continue
        if l.startswith("> "):
            l = l[2:]
        elif l == ">":
            l = ""
        l = re.sub(r"\[file: (.*?)\]", r"_(image: \1 - see Confluence page)_", l)
        out.append(l)
    return "\n".join(out)


def parse_tree():
    nodes, stack = [], []
    for raw in run("confluence", "tree", SPACE, "--depth", "10").splitlines():
        m = LINE.match(raw.rstrip("\r"))
        if not m:
            continue
        depth = raw.index(m.group(2)) // 4
        title, kind, pid = m.group(2), m.group(3), m.group(4)
        stack = stack[:depth] + [title]
        nodes.append((depth, title, kind, pid, list(stack)))
    return nodes


def main():
    base = os.path.normpath(os.path.join(SRC, *BASE_PKG.split(".")))
    for depth, title, kind, pid, path in parse_tree():
        if depth == 0:
            continue  # space home page
        parts = [pkg_name(p) for p in path[1:]]
        pkg = BASE_PKG + "." + ".".join(parts)
        d = os.path.join(base, *parts)
        os.makedirs(d, exist_ok=True)
        if kind != "page":
            print(f"package only: {title} ({kind})")
            continue
        md = os.path.join(d, file_name(title))
        if os.path.exists(md) and not FORCE:
            print(f"skip (exists): {md}")
            continue
        with tempfile.NamedTemporaryFile(suffix=".md", delete=False) as t:
            tmp = t.name
        run("confluence", "content", "get", pid, "--detail", "full", "--format", "md",
            "--body-only", "--output-file", tmp)
        with open(tmp) as f:
            body = convert(f.read())
        os.unlink(tmp)
        url = f"https://spujar.atlassian.net/wiki/spaces/{SPACE}/pages/{pid}"
        with open(md, "w") as f:
            f.write(f"# {title}\n\nSource: {url}\n\n{body}\n")
        print(f"wrote {md}")


if __name__ == "__main__":
    main()
