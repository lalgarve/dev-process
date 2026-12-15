---
name: manual-verification
description: Writes a manual verification script with commands ready to paste, from scratch to the expected result, and runs it before delivering. Use when closing a code task, for a manual acceptance criterion or in a PR description.
---

> Português: [SKILL.md](SKILL.md)

# Manual verification

Rules: constitution, "Verificação manual: comandos prontos para copiar" and "Testes exigem a
infraestrutura de pé".

## The script, in this order

1. **Bring the environment up**: a block of commands from the repository root, with the
   environment stated.
   - Only the services the verification uses.
   - Rebuild the image whenever the code changed (e.g. `docker compose up --build`), so the old
     version is not what gets tested.
   - Clear the previous state when it gets in the way (e.g. `docker compose down -v` first).
2. **The verification commands** (request, query, script) with the real values already filled
   in: ports, keys, body. No `<fill in>`.
3. **The expected result of each command**, right below it: status, part of the response, query
   rows. Whoever verifies compares without interpreting.
4. **Tear the environment down**, when the verification leaves state behind.

Each command in its own block, so they can be copied one at a time.

## Before delivering

- Run the whole script, from scratch, when the environment allows. A mistake in the script shows
  up for the writer, not for the verifier.
- What could not be run goes into the `tasks.md` `Registro`, with the reason.
- The project's bring-up sequence is in the project's `processo/ambiente-de-teste.md` and
  `README.md`.
