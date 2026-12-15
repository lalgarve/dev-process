---
name: gherkin
description: Writes and reviews Gherkin .feature files as specification by example (one behavior per scenario, domain language, strict given/when/then, observable outcome). Use when creating, changing or reviewing acceptance scenarios and when referencing .feature files in a spec.
---

> Português: [SKILL.md](SKILL.md)
>
> Adapted from [AutomationPanda/gherkin-guidelines-for-ai](https://github.com/AutomationPanda/gherkin-guidelines-for-ai) (`gherkin-guidelines.md`), MIT License; modified. See `NOTICE`.

# Gherkin

Rules: constitution, "Idioma" (Gherkin in English) and "Adoção do spec-kit (Spec-Driven
Development)" (`.feature` files are the executable acceptance contract; `spec.md` references
them). Cucumber-compatible Gherkin: <https://cucumber.io/docs/gherkin/reference/>.

## Principles

- **Behavior, not implementation**: what the system does, not how.
- **Humans first**: anyone on the team understands what happens.
- **Specification by example**: each scenario is a concrete example.
- **One behavior per scenario**, and each scenario runs on its own.

## File and formatting

- One `Feature` per `.feature` file. **File name and folder follow the project** (its
  `processo/` or its existing `.feature` files); the original guide asks for kebab-case.
- Body of `Feature`, `Rule`, `Background`, `Scenario`, `Scenario Outline` and `Examples` indented
  by 2 spaces; lines under 120 characters.
- One blank line between sections and between scenarios; none between the steps of a scenario.
- Avoid comments: the scenario text explains itself.

## Feature, Background and vocabulary

- `Feature:` named after the behavior area, on one line; right below it, the story:
  `As a <role>` / `I want <goal>` / `So that <reason>`.
- `Background` only for a starting state shared by **several** scenarios in the file; at most
  one; short.
- One stable vocabulary for roles, objects and states: do not swap synonyms for the same thing.

## Scenarios

- One-line title, about the behavior.
- Declarative and at domain level: no selectors, clicks, "wait for", HTTP endpoints, SQL or schema
  in the steps, unless the behavior being specified lives at that layer (e.g. a service that only
  exists as an API).
- **State over navigation**: `Given the user is signed in as "Editor"`, not the path of screens to
  get there.
- Minimal but sufficient `Given`; concrete, realistic data (no `foo`, `bar`, `test`).
- Fewer than 10 steps; one concern per scenario (functionality apart from performance or
  accessibility).
- `Scenario Outline` only when the **same** behavior varies by input.

## Steps

- Third person, **present tense**, subject and predicate: `Then the system creates the
  competition`, not `should create`.
- Correct English; string parameters in double quotes; one step, one action or one assertion.
- `Given` sets up, `When` acts, `Then` checks, in that order, without repeating phases in the
  scenario. `And` continues the same step type; `But` sparingly; never `Or`.
- Observable `Then`: what changed, what the person sees, what the system reports. Never "it
  works".
- List data: a step table with short headers; large payload: a doc string (`"""`).

## Before finishing

- [ ] One behavior only; runs on its own
- [ ] Stable vocabulary; domain level, no screen or API mechanics
- [ ] Minimal `Given`; realistic data
- [ ] Present tense, third person; strict Given → When → Then; observable `Then`
- [ ] Blank line between scenarios; short scenario; table fits on one screen

## Skeleton

```gherkin
Feature: <behavior area>
  As a <role>
  I want <goal>
  So that <reason>

  Background:
    Given <shared starting state>

  Scenario: <single behavior>
    Given <context>
    When <action>
    Then <observable outcome>

  Scenario Outline: <same behavior, varying inputs>
    Given <context>
    When <action> with "<input>"
    Then the outcome is "<outcome>"

    Examples:
      | input   | outcome   |
      | <case1> | <result1> |
```
