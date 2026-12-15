---
name: exception-inventory
description: Faz o inventário das exceções e caminhos de erro de uma task ou spec e liga cada um ao teste que o exercita, ou justifica por escrito o que fica sem teste. Use ao escrever o tests.md, antes de dar uma task de código por concluída e antes de abrir a PR.
---

> English: [SKILL.en.md](SKILL.en.md)

# Inventário de exceções

Regras: constitution, "Critério de aceite: exceções e caminhos de erro exercitados por teste" e
"Documentação viva por feature (spec-kit)" (`tests.md`).

## Antes do código (no `tests.md`)

1. **Listar os caminhos de erro previstos no `plan.md`**: cada classe de exceção nova e cada ramo
   de erro (`catch`, handler de exceção, tradução de erro de um cliente, retry, fallback, código
   de saída diferente de zero).
2. **Uma linha por caminho** na seção "Caminhos de erro previstos" do `tests.md`: ID (`E1`,
   `E2`...), a exceção ou o ramo, onde nasce, o teste que vai exercitá-lo.
3. **O que fica sem teste** vai para "O que não será testado, e por quê", decidido antes da
   implementação.

## Antes de dar a task por concluída

1. **Procurar no diff** as exceções e os ramos de erro criados ou alterados. Exemplos de busca:
   `throw new`, `catch (`, `raise `, `except `, `@ExceptionHandler`, `sys.exit(`, `return 1`.
2. **Conferir cada um contra o `tests.md`**:
   - toda classe de exceção criada tem um teste que a faz ser lançada **pelo caminho real do
     código**, não um `new XException()` solto no teste;
   - todo ramo de erro é exercitado ao menos uma vez.
3. **Caminho que apareceu na implementação e não estava no `tests.md`**: entra lá com o seu
   teste (fase vermelha para ele também, skill `red-phase`).
4. **Muito difícil de exercitar**: a exceção à regra é explícita, nunca silenciosa: justificar no
   `plan.md` ou no `Registro` do `tasks.md` (qual caminho, por quê) e listar no chat ao abrir a
   PR, para quem revisa decidir.
