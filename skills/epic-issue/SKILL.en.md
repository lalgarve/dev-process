---
name: epic-issue
description: Creates and maintains a spec's epic Issue on GitHub (body linking spec, plan and tasks, task checklist, labels), ticks tasks and closes the Issue. Use when a spec is approved, when a task is done or when the spec is finished.
---

> Português: [SKILL.md](SKILL.md)

# Epic Issue

Rules: constitution, "Rastreamento de trabalho via Issues" and "Idioma" (Issue in English).

A spec's epic Issue is created and closed without waiting for a request. Any other Issue, or
editing an Issue beyond creating and closing the epic, only on request.

## Create (when the spec is approved)

1. **Title**: `Spec NN-NNN: <name in English>`.
2. **Body**, in English:
   - a line saying it is the spec's epic Issue (approved);
   - a paragraph summarizing the spec;
   - links to `spec.md`, `plan.md` and `tasks.md` (on the branch where they are);
   - `## Tasks (tasks.md)`: one checklist item per `tasks.md` row, `- [ ] T001 <summary>`.
3. **Labels**: the type of work (same taxonomy as commits: `docs`, `feat`...) and the iteration
   label (`iteration-N`, same `NN` as the spec folder). Project-specific labels: the project's
   `processo/issues.md`.
4. **Record the number** in the spec (`**Issue:** #N`) and in `tasks.md` ("Issue-épico" line and
   Issue column), in the same commit that marks the spec as approved.

## Maintain

- **Task done**: strike it in `tasks.md` (in the PR that resolves it) and tick the item on the
  Issue when asked.
- **New task in `tasks.md`**: add the checklist item, in the same position.
- Edit the body by reading the current one first and changing only the right line, so nothing
  someone else wrote is lost.

## Close

- The PR that finishes the spec carries `Closes #N`; or the Issue is closed as completed when
  every item is ticked.
- When done, say what changed on the Issue: GitHub does not refresh an open page.
