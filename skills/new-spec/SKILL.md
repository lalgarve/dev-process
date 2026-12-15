---
name: new-spec
description: Cria uma spec nova a partir dos templates (spec.md, plan.md, tests.md, tasks.md), com revisão humana entre as fases e decisões em aberto registradas. Use quando uma feature ou mudança não trivial precisa de especificação antes do código, ou quando pedirem uma spec nova.
---

> English: [SKILL.en.md](SKILL.en.md)
>
> Adaptado de [addyosmani/agent-skills](https://github.com/addyosmani/agent-skills) (`spec-driven-development` e `planning-and-task-breakdown`), licença MIT; modificado. Ver `NOTICE`.

# Nova spec

Regras: constitution, "Adoção do spec-kit (Spec-Driven Development)", "Documentação viva por
feature (spec-kit)" e "Nunca começar a implementar sem pedido explícito".

## As fases

```
spec.md → plan.md → tests.md → tasks.md → implementação
```

Cada fase é revisada por quem pediu antes da próxima. Nenhuma fase autoriza a seguinte: a
implementação só começa com pedido explícito.

## 0. Uma spec ou várias?

Se o pedido junta capacidades que poderiam ser entregues e verificadas separadamente (dados
próprios, consumidores diferentes, uma poderia sair sem reescrever as outras), propor antes a
divisão em specs, com a ordem e as dependências, e esperar a revisão.

## 1. Criar a pasta

- `specs/NN-NNN-slug/`: `NN` = iteração, `NNN` = sequência dentro dela, `slug` em kebab-case.
  Conferir a numeração no `specs/README.md` do projeto.
- Copiar os templates de `templates/`; não escrever do zero.

## 2. `spec.md`: o quê e por quê

- Resumo, motivação (o problema), requisitos funcionais numerados, requisitos não-funcionais,
  fora de escopo.
- Cenários de aceite: referenciar os `.feature` (Gherkin em inglês), sem repetir em prosa.
- **Decisões em aberto** numeradas, cada uma com uma proposta. Status: `rascunho`.

## 3. `plan.md`: como

- Contexto técnico, tabela de decisões (pergunta, decisão, status, raciocínio), estrutura,
  riscos. Validar contra a constitution.
- Cada decisão em aberto resolvida vira um commit `decision:` que atualiza a tabela (skill
  `commit`). Spec aprovada: status `aprovada (<quem>, <data>)` e a Issue-épico (skill
  `epic-issue`).

## 4. `tests.md`: o plano de testes

Só se a spec tiver código testável. Cada requisito e cada caminho de erro ligado ao teste que o
prova, com categoria e status; e o que não terá teste, e por quê (skill `exception-inventory`).

## 5. `tasks.md`: as tarefas

- Fatias verticais: cada task entrega algo que funciona e pode ser verificado, não uma camada
  inteira de cada vez.
- Tasks pequenas, com dependências explícitas e `[P]` nas que podem andar em paralelo.
- No fim: conferência do `tests.md` e verificação manual (skill `manual-verification`), quando há
  código.
- `## Registro`: comandos rodados e resultados, task a task.
