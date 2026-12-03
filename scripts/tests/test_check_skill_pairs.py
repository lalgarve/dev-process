"""Tests for scripts/check_skill_pairs.py (spec 05-067 of lalgarve/jogo-acoes, tests.md).

Each test builds a throwaway git repository with skill folders and runs the script as CI does:
    python3 scripts/check_skill_pairs.py --root <repo> [--base <ref>]
Exit codes: 0 = no problem, 1 = problems found (one line per problem), 2 = cannot check.
"""
import subprocess
import sys
from pathlib import Path

SCRIPT = Path(__file__).resolve().parents[1] / "check_skill_pairs.py"

FRONTMATTER = "---\nname: {name}\ndescription: Does {name}.\n---\n"
PT_BODY = "\n> English: [SKILL.en.md](SKILL.en.md)\n\n# {name}\n\nPasso a passo.\n"
EN_BODY = "\n> Português: [SKILL.md](SKILL.md)\n\n# {name}\n\nStep by step.\n"


def git(repo, *args):
    return subprocess.run(["git", "-C", str(repo), *args], check=True,
                          capture_output=True, text=True).stdout.strip()


def new_repo(tmp_path):
    repo = tmp_path / "repo"
    repo.mkdir()
    git(repo, "init", "-q", "-b", "main")
    git(repo, "config", "user.email", "test@example.com")
    git(repo, "config", "user.name", "Test")
    (repo / "README.md").write_text("# repo\n")
    commit_all(repo, "chore: start")
    return repo


def commit_all(repo, message):
    git(repo, "add", "-A")
    git(repo, "commit", "-q", "--allow-empty", "-m", message)
    return git(repo, "rev-parse", "HEAD")


def write_pt(repo, name, body=PT_BODY):
    folder = repo / "skills" / name
    folder.mkdir(parents=True, exist_ok=True)
    (folder / "SKILL.md").write_text(FRONTMATTER.format(name=name) + body.format(name=name))


def write_en(repo, name, body=EN_BODY):
    folder = repo / "skills" / name
    folder.mkdir(parents=True, exist_ok=True)
    (folder / "SKILL.en.md").write_text(FRONTMATTER.format(name=name) + body.format(name=name))


def run_check(repo, base=None):
    command = [sys.executable, str(SCRIPT), "--root", str(repo)]
    if base is not None:
        command += ["--base", base]
    return subprocess.run(command, capture_output=True, text=True)


def test_accepts_complete_pair(tmp_path):
    # given
    repo = new_repo(tmp_path)
    write_pt(repo, "commit")
    write_en(repo, "commit")
    commit_all(repo, "feat: add commit skill")
    # when
    result = run_check(repo)
    # then
    assert result.returncode == 0, result.stdout + result.stderr
    assert result.stdout.strip() == ""


def test_accepts_change_to_both_sides(tmp_path):
    # given
    repo = new_repo(tmp_path)
    write_pt(repo, "commit")
    write_en(repo, "commit")
    base = commit_all(repo, "feat: add commit skill")
    write_pt(repo, "commit", PT_BODY + "Mais um passo.\n")
    write_en(repo, "commit", EN_BODY + "One more step.\n")
    commit_all(repo, "docs: extend commit skill")
    # when
    result = run_check(repo, base=base)
    # then
    assert result.returncode == 0, result.stdout + result.stderr


def test_ignores_files_outside_skill_folders(tmp_path):
    # given
    repo = new_repo(tmp_path)
    (repo / "skills").mkdir()
    (repo / "skills" / ".gitkeep").write_text("")
    base = commit_all(repo, "chore: skills folder")
    (repo / "README.md").write_text("# repo\n\nMore.\n")
    (repo / "NOTICE").write_text("notice\n")
    commit_all(repo, "docs: readme")
    # when
    result = run_check(repo, base=base)
    # then
    assert result.returncode == 0, result.stdout + result.stderr


def test_accepts_one_side_change_with_declared_exemption(tmp_path):
    # given
    repo = new_repo(tmp_path)
    write_pt(repo, "commit")
    write_en(repo, "commit")
    base = commit_all(repo, "feat: add commit skill")
    write_en(repo, "commit", EN_BODY.replace("Step by step", "Step-by-step"))
    commit_all(repo, "docs: fix typo in commit skill\n\nSkill-Pair-Exempt: commit: typo in the English text only")
    # when
    result = run_check(repo, base=base)
    # then
    assert result.returncode == 0, result.stdout + result.stderr


def test_reports_missing_en(tmp_path):
    # given
    repo = new_repo(tmp_path)
    write_pt(repo, "commit")
    commit_all(repo, "feat: add commit skill")
    # when
    result = run_check(repo)
    # then
    assert result.returncode == 1
    assert "skills/commit: missing SKILL.en.md" in result.stdout


def test_reports_missing_pt(tmp_path):
    # given
    repo = new_repo(tmp_path)
    write_en(repo, "commit")
    commit_all(repo, "feat: add commit skill")
    # when
    result = run_check(repo)
    # then
    assert result.returncode == 1
    assert "skills/commit: missing SKILL.md" in result.stdout


def test_reports_missing_link_to_en(tmp_path):
    # given
    repo = new_repo(tmp_path)
    write_pt(repo, "commit", "\n# {name}\n\nPasso a passo.\n")
    write_en(repo, "commit")
    commit_all(repo, "feat: add commit skill")
    # when
    result = run_check(repo)
    # then
    assert result.returncode == 1
    assert "skills/commit/SKILL.md: missing link to SKILL.en.md" in result.stdout


def test_reports_link_not_at_top(tmp_path):
    # given
    repo = new_repo(tmp_path)
    write_pt(repo, "commit", "\n# {name}\n\nPasso a passo.\n\n> English: [SKILL.en.md](SKILL.en.md)\n")
    write_en(repo, "commit")
    commit_all(repo, "feat: add commit skill")
    # when
    result = run_check(repo)
    # then
    assert result.returncode == 1
    assert "skills/commit/SKILL.md: link to SKILL.en.md must be the first line after the frontmatter" in result.stdout


def test_reports_change_to_one_side_only(tmp_path):
    # given
    repo = new_repo(tmp_path)
    write_pt(repo, "commit")
    write_en(repo, "commit")
    base = commit_all(repo, "feat: add commit skill")
    write_pt(repo, "commit", PT_BODY + "Mais um passo.\n")
    head = commit_all(repo, "docs: extend commit skill")
    # when
    result = run_check(repo, base=base)
    # then
    assert result.returncode == 1
    assert f"{head[:7]}: skills/commit: SKILL.md changed without SKILL.en.md" in result.stdout


def test_fails_when_base_ref_is_missing(tmp_path):
    # given
    repo = new_repo(tmp_path)
    write_pt(repo, "commit")
    write_en(repo, "commit")
    commit_all(repo, "feat: add commit skill")
    # when
    result = run_check(repo, base="0000000000000000000000000000000000000000")
    # then
    assert result.returncode == 2
    assert "base ref not found: 0000000000000000000000000000000000000000" in result.stderr


def test_reports_every_problem_in_one_run(tmp_path):
    # given
    repo = new_repo(tmp_path)
    write_pt(repo, "commit")
    write_en(repo, "red-phase")
    write_pt(repo, "open-pr", "\n# {name}\n")
    write_en(repo, "open-pr")
    commit_all(repo, "feat: add skills")
    # when
    result = run_check(repo)
    # then
    assert result.returncode == 1
    lines = result.stdout.strip().splitlines()
    assert "skills/commit: missing SKILL.en.md" in lines
    assert "skills/red-phase: missing SKILL.md" in lines
    assert "skills/open-pr/SKILL.md: missing link to SKILL.en.md" in lines
