---
name: red-phase
description: Conduz a fase vermelha: escreve os testes de uma task antes do código, roda contra o código como está, confirma que falham pelo motivo certo e registra a prova (commit test e saída da falha). Use antes de qualquer feat ou fix, inclusive correção de bug e código que ainda não existe.
---

> English: [SKILL.en.md](SKILL.en.md)
>
> Adaptado de [addyosmani/agent-skills](https://github.com/addyosmani/agent-skills) (`test-driven-development`), licença MIT; modificado. Ver `NOTICE`.

# Fase vermelha

Regras: constitution, "Fase vermelha: testes antes do código, com prova", "Estrutura do teste:
given/when/then", "Critério para mock" e "Testes exigem a infraestrutura de pé".

## Passo a passo

1. **Pegar os testes da task no `tests.md`** da spec (linhas `planejado`).
2. **Escrever os testes**, com `// given`, `// when`, `// then`.
3. **Código que ainda não existe**: no mesmo commit de teste (ou num segundo `test:` antes do
   código), o mínimo para o teste rodar:
   - só a assinatura (classe, método, script com os argumentos) e um retorno neutro: zero,
     vazio, `null`, código de saída 0, nenhuma ação; nenhuma lógica;
   - nunca `UnsupportedOperationException`, `NotImplementedError` ou parecido: a falha viraria
     "exceção inesperada", que não conta.
4. **Rodar contra o código como está.** Cada teste novo tem que falhar por uma asserção sobre o
   comportamento que falta. Falha de compilação, de ambiente (infraestrutura fora do ar, arquivo
   que não existe) ou exceção inesperada **não conta**: parar e perguntar, sem mudar o teste e
   sem adiantar código.
5. **Commit `test:`** com os testes (skill `commit`): `test: <resumo> (spec NN-NNN)`.
6. **Registrar no `Registro` do `tasks.md`**: o comando rodado e, para cada teste novo, a
   asserção e o valor obtido (ex.: `assert 0 == 1`). Teste que já passava (contra o código antigo
   ou contra o stub, em geral os de "aceita") também entra, com o porquê. No `tests.md`, o status
   vai para `vermelho`.
7. **Só então o código**, no commit `feat:`/`fix:`. Rodar de novo: verde. No `tests.md`, `verde`
   e a linha riscada.

## Correção de bug

Não começar pela correção. Primeiro um teste que reproduz o bug e falha (confirma o bug); depois
a correção; o teste passa e fica protegendo contra a volta do bug.

## Exemplo

A checagem de pares pt/en do `dev-process`: `test:` com os 11 testes (falhavam só porque o script
não existia, o que não conta), `test:` com o stub que sai com 0 (7 falham pela asserção, 4 de
"aceita" passam e foram registrados), `feat:` com a checagem (11 passam).
