---
name: sensitive-data
description: Oculta dado sensível ou pessoal (credencial, token, e-mail, documento, telefone) em log, mensagem de erro, auditoria e outras saídas, tratando o campo na origem, nunca o texto pronto. Use ao criar ou alterar log, ao acrescentar um campo a ocultar e ao corrigir um vazamento apontado em revisão.
---

> English: [SKILL.en.md](SKILL.en.md)

# Dados sensíveis

Regra: constitution, "Dados sensíveis fora das saídas".

A decisão central: ocultar o dado **onde o código ainda sabe o que ele é** (campo, parâmetro,
tipo). No texto pronto, só dá para adivinhar.

## Passo a passo

1. **Listar antes de codar**: cada dado, o nome dos campos e parâmetros que o carregam, e as saídas
   por onde ele passa (log, resposta de erro, auditoria, fila, métrica). Um dado costuma ter mais de
   um nome (`email`, `emails`, `recipientEmail`) e aparecer dentro de outro (a URL que contém o token).
2. **Propor o tratamento de cada um e esperar o ok**:
   - **omitir**: credencial (senha, token, id de sessão, chave) e qualquer URL que a contenha, sempre;
   - **mostrar em parte**: dado pessoal que ajuda a investigar (ex.: `joao@***`);
   - **manter**: só com o motivo escrito.
3. **Escolher o lugar**, na primeira opção que servir:
   1. não passar o dado para a saída;
   2. ocultar pelo nome do campo ou do parâmetro, antes de virar texto;
   3. dar ao dado um tipo próprio, cujo `toString()` já sai oculto.
4. **Manter uma lista só** de nomes e tratamentos. Um campo novo é uma linha na lista e um teste, sem
   lógica nova.
5. **Na dúvida, omitir**: se o nome do parâmetro não está disponível, o valor não sai.
6. **Limitar o tamanho** do que vai para a saída. O corte vem depois da ocultação.

## Texto livre

Mensagem de auditoria, texto de exceção, frase montada: não procurar o dado dentro dela com regex.
Montar a mensagem já sem o dado, ou omitir o texto inteiro.

## Testes

Para cada campo da lista, um caso em cada caminho que existir:

- como argumento e como retorno;
- dentro de outro objeto e dentro do item de uma lista;
- no caminho alternativo, quando a serialização falha: um `toString()` pode mostrar tudo;
- um campo comum ao lado, que continua aparecendo.

## Parar e perguntar

Qualquer um destes sinais diz que a ocultação está no lugar errado. Não acrescentar mais uma exceção:

- o código precisa decidir se um texto "parece" e-mail, token ou documento;
- a mesma correção volta pela segunda vez, com outro formato do mesmo dado;
- o teste novo é sobre o que **não** é o dado (`@` que não é de e-mail).

## Exemplo

No `jogo-acoes` (achado APP-004), `token` e `httpSessionId` foram omitidos pelo nome do campo: uma
lista curta, que não precisou de ajuste. O domínio dos e-mails foi ocultado por regex no texto pronto.
Vieram a parte local entre aspas, o `@` que não é e-mail e um estouro de pilha com texto longo, cada um
com mais código. O certo era tratar os campos de e-mail e cortar no último `@`.
