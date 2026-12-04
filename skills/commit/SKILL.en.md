---
name: commit
description: Writes and makes commits in the process format (semantic type, English message with the why, one concern per commit). Use whenever committing, including decision commits and red-phase test commits.
---

> Português: [SKILL.md](SKILL.md)
>
> Adapted from [addyosmani/agent-skills](https://github.com/addyosmani/agent-skills) (`git-workflow-and-versioning`), MIT License; modified. See `NOTICE`.

# Commit

Rules: constitution, "Commits semânticos" and "Idioma" (message in English).

## Before committing

1. **One concern per commit.** Refactoring, new behavior, formatting and documentation are
   separate commits. If the diff mixes them, split it (`git add -p`) first.
2. **Check what goes in**: `git status` and `git diff --staged`. No generated files, secrets
   (`.env`, credentials) or files from another line of work.
3. **Pick the type** from the constitution's table: `feat`, `fix`, `refactor`, `test`, `docs`,
   `chore`, `decision`.
   - `decision`: a commit of its own when an open question is settled, updating the decision
     table in `plan.md` in the same commit.
   - `test`: in the red phase, tests go in before the `feat:`/`fix:` (skill `red-phase`).

## The message

Written in English from the start, not translated afterwards.

1. **Title**: `<type>: <summary in the imperative>`, short. Cite the spec when there is one:
   `feat: add the pair check (spec 05-067)`.
2. **Why** (paragraph): the problem or reasoning behind the change. Do not repeat what the diff
   already shows.
3. **What** (list, optional): the concrete changes, when the why alone does not guide the
   reviewer.
4. **Validation** (optional): what was run in this session to confirm it works, with the result
   (e.g. "11 passed").
5. **Reference** (optional): the open decision or Issue the commit settles (`Closes #N` when it
   closes one).

Example:

```
feat: check that every skill has its pt/en pair (spec 05-067)

Each folder under skills/ needs SKILL.md and SKILL.en.md, and SKILL.md links to
the English file right after the frontmatter. A one-side change needs an explicit
Skill-Pair-Exempt trailer, so a forgotten translation fails CI instead of drifting.

Validated in this session: 11 passed.
```

## After

- Push to the line-of-work branch, never to the main branch (skill `open-pr`).
- If the project has a message hook (e.g. `.githooks/commit-msg`), enable it once per clone:
  `git config core.hooksPath .githooks`. Project detail: the project's `processo/`.
