---
name: red-phase
description: Runs the red phase: writes a task's tests before the code, runs them against the code as it is, confirms they fail for the right reason and records the proof (test commit and failure output). Use before any feat or fix, including bug fixes and code that does not exist yet.
---

> Português: [SKILL.md](SKILL.md)
>
> Adapted from [addyosmani/agent-skills](https://github.com/addyosmani/agent-skills) (`test-driven-development`), MIT License; modified. See `NOTICE`.

# Red phase

Rules: constitution, "Fase vermelha: testes antes do código, com prova", "Estrutura do teste:
given/when/then", "Critério para mock" and "Testes exigem a infraestrutura de pé".

## Step by step

1. **Take the task's tests from the spec's `tests.md`** (`planejado` rows).
2. **Write the tests**, with `// given`, `// when`, `// then`.
3. **Code that does not exist yet**: in the same test commit (or a second `test:` before the
   code), the minimum for the test to run:
   - only the signature (class, method, script with its arguments) and a neutral result: zero,
     empty, `null`, exit code 0, no action; no logic;
   - never `UnsupportedOperationException`, `NotImplementedError` or similar: the failure would
     be an "unexpected exception", which does not count.
4. **Run against the code as it is.** Each new test must fail on an assertion about the missing
   behavior. A compilation failure, an environment failure (infrastructure down, missing file) or
   an unexpected exception **does not count**: stop and ask, without changing the test or getting
   ahead with code.
5. **`test:` commit** with the tests (skill `commit`): `test: <summary> (spec NN-NNN)`.
6. **Record it in the `tasks.md` `Registro`**: the command run and, for each new test, the
   assertion and the value obtained (e.g. `assert 0 == 1`). A test that already passed (against
   the old code or the stub, usually the "accepts" ones) is recorded too, with the reason. In
   `tests.md`, the status becomes `vermelho`.
7. **Only then the code**, in the `feat:`/`fix:` commit. Run again: green. In `tests.md`, `verde`
   and the row struck through.

## Bug fixes

Do not start with the fix. First a test that reproduces the bug and fails (confirming the bug);
then the fix; the test passes and keeps guarding against the bug coming back.

## Example

The dev-process pt/en pair check: `test:` with the 11 tests (they failed only because the script
did not exist, which does not count), `test:` with the stub that exits 0 (7 fail on the
assertion, 4 "accepts" tests pass and were recorded), `feat:` with the check (11 pass).
