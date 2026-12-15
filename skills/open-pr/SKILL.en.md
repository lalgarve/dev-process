---
name: open-pr
description: Organizes branches and Pull Requests in the process (one branch per line of work, reused after merge; PR in English, only when asked). Use when creating or choosing a branch, when pushing, and when asked to open, edit or merge a PR.
---

> Português: [SKILL.md](SKILL.md)

# Branch and Pull Request

Rules: constitution, "Branches e Pull Requests", "Idioma" and "Nunca começar a implementar sem
pedido explícito".

## Branch

1. **Before creating a branch, look for the one of the same line of work** (branch or open PR of
   the same spec or iteration) and reuse it. A small continuation, docs-only or a CI fix, is still
   the same line of work; switching session or tool does not change that.
2. **PR already merged and the work continues**: recreate the same branch from the updated main
   branch instead of opening another one.
3. **Never commit to the main branch** (`main`/`master`): every change goes in through a PR.
4. A branch does not stack unrelated work.

## Push

- Commit and push to the branch is the default flow (skill `commit`).
- Push rejected because the remote has commits missing here: `git fetch` and merge, never
  `--force` on someone else's branch.

## Pull Request

1. **Open, edit, merge or close a PR only when asked** ("open the PR"). Recovering something left
   out of a merge is not a request for a new PR.
2. **Title and description in English**: the title becomes the body of the merge commit on main.
3. **Description**: what changes and why, the verification done (commands and result), what was
   left out, and `Closes #N` for the epic Issue or the task's Issue.
4. **The PR already brings `tasks.md` up to date**: resolved tasks struck through and the
   `Registro` with the verification, so the merge makes both true at once.
5. Exceptions to the exception criterion (an error path without a test) are listed in the chat
   when the PR is opened, for the reviewer to decide.

## After the merge

- Conflict with main: merge main into the branch, resolve, push, and tell whoever asked what
  changed in each file.
- Project detail (branch protection, required checks): the project's `processo/`.
