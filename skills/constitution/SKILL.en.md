---
name: constitution
description: Looks up the process constitution (principles for building software with specs, commits, PRs, Issues, tests and documentation). Use before any commit, Issue or PR, when starting or reviewing a spec, or when a process rule is in doubt.
---

> Português: [SKILL.md](SKILL.md)

# Constitution

The constitution is the source of truth for the process: what must be true and why. It lives in
[`../../constitution/constitution.md`](../../constitution/constitution.md), at the root of this
plugin (written in Portuguese). The other skills teach how to comply with a rule; the obligation
always lives in the constitution.

## How to use it

1. **Read the section the task touches**, by its title, before acting: for example "Commits
   semânticos" before a commit, "Branches e Pull Requests" before a PR, "Fase vermelha: testes
   antes do código, com prova" before writing code.
2. **Look for the project detail** where the section points: `processo/<file>.md` is the file of
   the project that adopted the constitution, under `memory/processo/`. If the file does not
   exist, the rule still applies; only the local detail is missing.
3. **Follow the rule as written.** If a step looks impossible or wrong, stop and ask before
   deviating (section "Nunca desviar de uma diretiva sem perguntar").
4. **Cite the rule by its section title** in a spec, plan, commit or answer, without copying its
   text.

## What the constitution is not

- It is not the place for a project's detail (names, ports, commands): that lives in the
  project's `memory/processo/`.
- It does not change for a session's convenience: a lesson that changes a rule only applies once
  it is in the constitution's text, by commit.
