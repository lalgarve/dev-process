---
name: constitution
description: Consulta a constitution do processo (princípios de como desenvolver software com specs, commits, PRs, Issues, testes e documentação). Use antes de qualquer commit, Issue ou PR, ao começar ou revisar uma spec, ou quando houver dúvida sobre uma regra de processo.
---

> English: [SKILL.en.md](SKILL.en.md)

# Constitution

A constitution é a fonte da verdade do processo: o que precisa ser verdade e por quê. Ela fica
em [`../../constitution/constitution.md`](../../constitution/constitution.md), na raiz deste
plugin. As outras skills ensinam a cumprir uma regra; a obrigação está sempre na constitution.

## Como usar

1. **Ler a seção que a tarefa toca**, pelo título, antes de agir: por exemplo, "Commits
   semânticos" antes de um commit, "Branches e Pull Requests" antes de uma PR, "Fase vermelha:
   testes antes do código, com prova" antes de escrever código.
2. **Procurar o detalhe do projeto** onde a seção aponta: `processo/<arquivo>.md` é o arquivo do
   projeto que adotou a constitution, em `memory/processo/`. Se o arquivo não existir, a regra
   vale do mesmo jeito; só falta o detalhe local.
3. **Seguir a regra como está escrita.** Se um passo parecer impossível ou errado, parar e
   perguntar antes de desviar (seção "Nunca desviar de uma diretiva sem perguntar").
4. **Citar a regra pelo título da seção** em spec, plano, commit ou resposta, sem copiar o texto
   dela.

## O que a constitution não é

- Não é o lugar do detalhe de um projeto (nomes, portas, comandos): isso fica em
  `memory/processo/` do projeto.
- Não muda por conveniência de uma sessão: uma lição que muda uma regra só passa a valer quando
  entra no texto da constitution, por commit.
