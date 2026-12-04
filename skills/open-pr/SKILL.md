---
name: open-pr
description: Organiza branch e Pull Request no processo (um branch por linha de trabalho, reaproveitado depois do merge; PR em inglês, só quando pedida). Use ao criar ou escolher um branch, ao fazer push e quando pedirem para abrir, editar ou mesclar uma PR.
---

> English: [SKILL.en.md](SKILL.en.md)

# Branch e Pull Request

Regras: constitution, "Branches e Pull Requests", "Idioma" e "Nunca começar a implementar sem
pedido explícito".

## Branch

1. **Antes de criar um branch, procurar o da mesma linha de trabalho** (branch ou PR aberta da
   mesma spec ou iteração) e reaproveitá-lo. Uma continuação pequena, só de documentação ou de
   CI, ainda é a mesma linha de trabalho; trocar de sessão ou de ferramenta não muda isso.
2. **PR já mesclada e o trabalho continua**: recriar o mesmo branch a partir do principal
   atualizado, em vez de abrir outro.
3. **Nunca commitar no principal** (`main`/`master`): toda mudança entra por PR.
4. Um branch não empilha trabalhos sem relação.

## Push

- Commit e push no branch são o fluxo padrão (skill `commit`).
- Push rejeitado porque o remoto tem commits que faltam aqui: `git fetch` e merge, nunca
  `--force` em branch de outra pessoa.

## Pull Request

1. **Só abrir, editar, mesclar ou fechar PR quando pedirem** ("abre a PR"). Recuperar algo que
   ficou fora de um merge não é pedido de PR nova.
2. **Título e descrição em inglês**: o título vira o corpo do merge commit no principal.
3. **Descrição**: o que muda e por quê, a verificação feita (comandos e resultado), o que ficou
   de fora, e `Closes #N` para a Issue-épico ou a Issue da task.
4. **A PR já traz o `tasks.md` em dia**: tasks resolvidas riscadas e o `Registro` com a
   verificação, para o merge tornar as duas coisas verdadeiras juntas.
5. Exceções ao critério de exceções (caminho de erro sem teste) são listadas no chat ao abrir a
   PR, para quem revisa decidir.

## Depois do merge

- Conflito com o principal: merge do principal no branch, resolver, push, e avisar quem pediu
  com o que mudou em cada arquivo.
- Detalhe do projeto (proteção de branch, checks obrigatórios): `processo/` do projeto.
