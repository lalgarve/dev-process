#!/usr/bin/env python3
"""Check that every skill has its Portuguese/English pair (spec 05-067 of lalgarve/jogo-acoes).

Rules:
- every folder under skills/ has SKILL.md (Portuguese) and SKILL.en.md (English);
- the first non-blank line of SKILL.md after the frontmatter links to SKILL.en.md;
- with --base, every commit in base..HEAD that changes one file of a pair changes the other
  too, unless its message carries the trailer "Skill-Pair-Exempt: <skill>: <reason>".

Exit codes: 0 = no problem, 1 = problems found (one line each on stdout), 2 = cannot check.
"""
import argparse
import re
import subprocess
import sys
from pathlib import Path

PT = "SKILL.md"
EN = "SKILL.en.md"
LINK = re.compile(r"\]\(\s*(\./)?SKILL\.en\.md\s*\)")
SKILL_FILE = re.compile(r"^skills/([^/]+)/(SKILL\.md|SKILL\.en\.md)$")
EXEMPT = re.compile(r"^Skill-Pair-Exempt:\s*([^:\s]+)\s*:\s*\S", re.MULTILINE)


class CannotCheck(Exception):
    pass


def body_lines(text):
    lines = text.splitlines()
    if lines and lines[0].strip() == "---":
        for index in range(1, len(lines)):
            if lines[index].strip() == "---":
                return lines[index + 1:]
    return lines


def check_folders(root):
    problems = []
    skills = root / "skills"
    if not skills.is_dir():
        return problems
    for folder in sorted(p for p in skills.iterdir() if p.is_dir()):
        name = f"skills/{folder.name}"
        pt, en = folder / PT, folder / EN
        if not pt.is_file():
            problems.append(f"{name}: missing {PT}")
        if not en.is_file():
            problems.append(f"{name}: missing {EN}")
        if pt.is_file():
            lines = body_lines(pt.read_text(encoding="utf-8"))
            first = next((line for line in lines if line.strip()), "")
            if LINK.search(first):
                continue
            if any(LINK.search(line) for line in lines):
                problems.append(f"{name}/{PT}: link to {EN} must be the first line after the frontmatter")
            else:
                problems.append(f"{name}/{PT}: missing link to {EN}")
    return problems


def git(root, *args):
    result = subprocess.run(["git", "-C", str(root), *args], capture_output=True, text=True)
    if result.returncode != 0:
        raise CannotCheck(f"git {' '.join(args)} failed: {result.stderr.strip()}")
    return result.stdout


def check_commits(root, base):
    if subprocess.run(["git", "-C", str(root), "rev-parse", "--verify", "--quiet", f"{base}^{{commit}}"],
                      capture_output=True).returncode != 0:
        raise CannotCheck(f"base ref not found: {base}")
    problems = []
    for commit in git(root, "rev-list", "--reverse", "--no-merges", f"{base}..HEAD").split():
        changed = {}
        for path in git(root, "diff-tree", "--no-commit-id", "--name-only", "-r", commit).splitlines():
            match = SKILL_FILE.match(path)
            if match:
                changed.setdefault(match.group(1), set()).add(match.group(2))
        exempt = set(EXEMPT.findall(git(root, "log", "-1", "--format=%B", commit)))
        for skill, files in sorted(changed.items()):
            if len(files) == 2 or skill in exempt:
                continue
            (only,) = files
            other = EN if only == PT else PT
            problems.append(f"{commit[:7]}: skills/{skill}: {only} changed without {other}")
    return problems


def main(argv=None):
    parser = argparse.ArgumentParser(description="Check that every skill has its pt/en pair.")
    parser.add_argument("--root", default=".", help="repository root")
    parser.add_argument("--base", help="base ref; commits in base..HEAD are checked for one-side changes")
    args = parser.parse_args(argv)
    root = Path(args.root)
    try:
        problems = check_folders(root)
        if args.base:
            problems += check_commits(root, args.base)
    except CannotCheck as error:
        print(f"check_skill_pairs: {error}", file=sys.stderr)
        return 2
    for problem in problems:
        print(problem)
    return 1 if problems else 0


if __name__ == "__main__":
    sys.exit(main())
