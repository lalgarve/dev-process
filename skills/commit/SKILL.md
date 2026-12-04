---
name: commit
description: Escreve e faz commits no formato do processo (tipo semântico, mensagem em inglês com o porquê, um assunto por commit). Use sempre que for commitar, inclusive commits de decisão (decision) e de testes da fase vermelha.
---

> English: [SKILL.en.md](SKILL.en.md)
>
> Adaptado de [addyosmani/agent-skills](https://github.com/addyosmani/agent-skills) (`git-workflow-and-versioning`), licença MIT; modificado. Ver `NOTICE`.

# Commit

Regras: constitution, "Commits semânticos" e "Idioma" (mensagem em inglês).

## Antes de commitar

1. **Um assunto por commit.** Refatoração, comportamento novo, formatação e documentação são
   commits separados. Se o diff mistura, dividir (`git add -p`) antes.
2. **Conferir o que entra**: `git status` e `git diff --staged`. Nada de arquivo gerado, segredo
   (`.env`, credenciais) ou arquivo de outra linha de trabalho.
3. **Escolher o tipo** pela tabela da constitution: `feat`, `fix`, `refactor`, `test`, `docs`,
   `chore`, `decision`.
   - `decision`: commit próprio quando uma pergunta em aberto é resolvida, atualizando a tabela
     de decisões do `plan.md` no mesmo commit.
   - `test`: na fase vermelha, os testes entram antes do `feat:`/`fix:` (skill `red-phase`).

## A mensagem

Escrita já em inglês, não traduzida depois.

1. **Título**: `<tipo>: <resumo no imperativo>`, curto. Citar a spec quando houver:
   `feat: add the pair check (spec 05-067)`.
2. **Por quê** (parágrafo): o problema ou o raciocínio por trás da mudança. Não repetir o que o
   diff já mostra.
3. **O quê** (lista, opcional): as mudanças concretas, quando o porquê sozinho não orienta quem
   revisa.
4. **Validação** (opcional): o que foi rodado nesta sessão para confirmar que funciona, com o
   resultado (ex.: "11 passed").
5. **Referência** (opcional): a decisão em aberto ou a Issue que o commit resolve
   (`Closes #N` quando fecha).

Exemplo:

```
feat: check that every skill has its pt/en pair (spec 05-067)

Each folder under skills/ needs SKILL.md and SKILL.en.md, and SKILL.md links to
the English file right after the frontmatter. A one-side change needs an explicit
Skill-Pair-Exempt trailer, so a forgotten translation fails CI instead of drifting.

Validated in this session: 11 passed.
```

## Depois

- Push no branch da linha de trabalho, nunca no principal (skill `open-pr`).
- Se o projeto tem hook de mensagem (ex.: `.githooks/commit-msg`), ativar uma vez por clone:
  `git config core.hooksPath .githooks`. Detalhe do projeto: `processo/` do projeto.
