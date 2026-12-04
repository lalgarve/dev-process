---
name: new-spec
description: Creates a new spec from the templates (spec.md, plan.md, tests.md, tasks.md), with human review between phases and open decisions recorded. Use when a feature or non-trivial change needs a specification before code, or when asked for a new spec.
---

> Português: [SKILL.md](SKILL.md)
>
> Adapted from [addyosmani/agent-skills](https://github.com/addyosmani/agent-skills) (`spec-driven-development` and `planning-and-task-breakdown`), MIT License; modified. See `NOTICE`.

# New spec

Rules: constitution, "Adoção do spec-kit (Spec-Driven Development)", "Documentação viva por
feature (spec-kit)" and "Nunca começar a implementar sem pedido explícito".

## The phases

```
spec.md → plan.md → tests.md → tasks.md → implementation
```

Whoever asked reviews each phase before the next. No phase authorizes the next one:
implementation only starts on an explicit request.

## 0. One spec or several?

If the request bundles capabilities that could be delivered and verified separately (their own
data, different consumers, one could ship without rewriting the others), first propose splitting
it into specs, with order and dependencies, and wait for the review.

## 1. Create the folder

- `specs/NN-NNN-slug/`: `NN` = iteration, `NNN` = sequence within it, `slug` in kebab-case.
  Check the numbering in the project's `specs/README.md`.
- Copy the templates from `templates/`; do not write from scratch.

## 2. `spec.md`: what and why

- Summary, motivation (the problem), numbered functional requirements, non-functional
  requirements, out of scope.
- Acceptance scenarios: reference the `.feature` files (Gherkin in English), without repeating
  them in prose.
- Numbered **open decisions**, each with a proposal. Status: `rascunho` (draft).

## 3. `plan.md`: how

- Technical context, decision table (question, decision, status, reasoning), structure, risks.
  Validate against the constitution.
- Each settled open decision becomes a `decision:` commit that updates the table (skill
  `commit`). Spec approved: status `aprovada (<who>, <date>)` and the epic Issue (skill
  `epic-issue`).

## 4. `tests.md`: the test plan

Only if the spec has testable code. Each requirement and each error path linked to the test that
proves it, with category and status; and what will not be tested, and why (skill
`exception-inventory`).

## 5. `tasks.md`: the tasks

- Vertical slices: each task delivers something that works and can be verified, not a whole layer
  at a time.
- Small tasks, explicit dependencies and `[P]` on those that can run in parallel.
- At the end: the `tests.md` check and the manual verification (skill `manual-verification`),
  when there is code.
- `## Registro`: commands run and results, task by task.
