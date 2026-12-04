---
name: exception-inventory
description: Inventories the exceptions and error paths of a task or spec and links each one to the test that exercises it, or justifies in writing what stays untested. Use when writing tests.md, before calling a code task done and before opening the PR.
---

> Português: [SKILL.md](SKILL.md)

# Exception inventory

Rules: constitution, "Critério de aceite: exceções e caminhos de erro exercitados por teste" and
"Documentação viva por feature (spec-kit)" (`tests.md`).

## Before the code (in `tests.md`)

1. **List the error paths planned in `plan.md`**: each new exception class and each error branch
   (`catch`, exception handler, translation of a client's error, retry, fallback, non-zero exit
   code).
2. **One row per path** in the "Caminhos de erro previstos" section of `tests.md`: ID (`E1`,
   `E2`...), the exception or branch, where it starts, the test that will exercise it.
3. **What stays untested** goes into "O que não será testado, e por quê", decided before the
   implementation.

## Before calling the task done

1. **Search the diff** for exceptions and error branches created or changed. Example searches:
   `throw new`, `catch (`, `raise `, `except `, `@ExceptionHandler`, `sys.exit(`, `return 1`.
2. **Check each one against `tests.md`**:
   - every exception class created has a test that makes it be thrown **through the real code
     path**, not a bare `new XException()` in the test;
   - every error branch is exercised at least once.
3. **A path that appeared during implementation and was not in `tests.md`**: goes in there with
   its test (red phase for it too, skill `red-phase`).
4. **Too hard to exercise**: the exception to the rule is explicit, never silent: justify it in
   `plan.md` or in the `tasks.md` `Registro` (which path, why) and list it in the chat when the
   PR is opened, for the reviewer to decide.
