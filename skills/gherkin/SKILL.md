---
name: gherkin
description: Escreve e revisa arquivos .feature em Gherkin como especificação por exemplo (um comportamento por cenário, linguagem de domínio, given/when/then estrito, resultado observável). Use ao criar, alterar ou revisar cenários de aceite e ao referenciar .feature numa spec.
---

> English: [SKILL.en.md](SKILL.en.md)
>
> Adaptado de [AutomationPanda/gherkin-guidelines-for-ai](https://github.com/AutomationPanda/gherkin-guidelines-for-ai) (`gherkin-guidelines.md`), licença MIT; modificado. Ver `NOTICE`.

# Gherkin

Regras: constitution, "Idioma" (Gherkin em inglês) e "Adoção do spec-kit (Spec-Driven
Development)" (os `.feature` são o contrato de aceite executável; o `spec.md` os referencia).
Gherkin compatível com o Cucumber: <https://cucumber.io/docs/gherkin/reference/>.

## Princípios

- **Comportamento, não implementação**: o quê o sistema faz, não como.
- **Para gente primeiro**: qualquer pessoa do time entende o que acontece.
- **Especificação por exemplo**: cada cenário é um exemplo concreto.
- **Um comportamento por cenário**, e cada cenário roda sozinho.

## Arquivo e formatação

- Um `Feature` por arquivo `.feature`. **Nome do arquivo e pasta seguem o projeto** (o
  `processo/` ou os `.feature` existentes do projeto); o guia original pede kebab-case.
- Corpo de `Feature`, `Rule`, `Background`, `Scenario`, `Scenario Outline` e `Examples` indentado
  com 2 espaços; linhas com menos de 120 caracteres.
- Uma linha em branco entre seções e entre cenários; nenhuma entre os passos de um cenário.
- Evitar comentários: o texto do cenário se explica.

## Feature, Background e vocabulário

- `Feature:` com o nome da área de comportamento, numa linha só; logo abaixo, a história:
  `As a <role>` / `I want <goal>` / `So that <reason>`.
- `Background` só para o estado inicial comum a **vários** cenários do arquivo; no máximo um;
  curto.
- Um vocabulário estável para papéis, objetos e estados: não trocar sinônimos para a mesma coisa.

## Cenários

- Título de uma linha, sobre o comportamento.
- Declarativo e no nível do domínio: sem seletor, clique, "espera", endpoint HTTP, SQL ou schema
  nos passos, a não ser que o comportamento especificado seja justamente nessa camada (ex.: um
  serviço que só existe como API).
- **Estado em vez de navegação**: `Given the user is signed in as "Editor"`, não o caminho de
  telas até lá.
- `Given` mínimo e suficiente; dados concretos e realistas (nada de `foo`, `bar`, `test`).
- Menos de 10 passos; uma preocupação por cenário (funcionalidade separada de desempenho ou
  acessibilidade).
- `Scenario Outline` só quando o **mesmo** comportamento varia de entrada.

## Passos

- Terceira pessoa, **presente**, sujeito e predicado: `Then the system creates the competition`,
  não `should create`.
- Inglês correto; parâmetros de texto entre aspas duplas; um passo, uma ação ou uma asserção.
- `Given` prepara, `When` age, `Then` confere, nessa ordem, sem repetir fases no cenário. `And`
  continua o mesmo tipo de passo; `But` com moderação; nunca `Or`.
- `Then` observável: o que mudou, o que a pessoa vê, o que o sistema informa. Nunca "it works".
- Dados em lista: tabela no passo, com cabeçalhos curtos; payload grande: doc string (`"""`).

## Antes de fechar

- [ ] Um comportamento só; roda sozinho
- [ ] Vocabulário estável; nível do domínio, sem mecânica de tela ou de API
- [ ] `Given` mínimo; dados realistas
- [ ] Presente, terceira pessoa; Given → When → Then estrito; `Then` observável
- [ ] Linha em branco entre cenários; cenário curto; tabela cabe numa tela

## Esqueleto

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
