# dev-process

> Português: [README.md](README.md)

Spec-driven development process for Claude Code, reusable across projects and versioned: each
project pins the version it uses.

The repository holds:

- **Project-agnostic constitution** (`constitution/`): the process principles, what and why.
- **Process skills** (`skills/`): the step by step to comply with the constitution. A skill
  creates no new obligation; the obligation lives in the constitution.
- **Given/when/then Checkstyle check** (`checkstyle-checks/`): Java module published to Maven
  Central.

Work in progress: the skeleton exists and the content arrives gradually (spec 05-067 of
[`jogo-acoes`](https://github.com/lalgarve/jogo-acoes)).

## Installation

```
/plugin install dev-process --marketplace lalgarve/dev-process
```

## Conventions

- **Two languages.** Each skill has its Portuguese `SKILL.md` (the file Claude Code loads), with a
  link at the top to the English `SKILL.en.md` in the same folder. Every change updates both in
  the same commit.
- **English names.** Skill, plugin and repository names are identifiers and become commands
  (`/dev-process:<skill>`), so they are in English even when the content is Portuguese.

## License

[Apache-2.0](LICENSE). Content adapted from other projects, and each one's license, is listed in
[`NOTICE`](NOTICE).
