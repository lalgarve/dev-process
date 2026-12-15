---
name: epic-issue
description: Cria e mantém a Issue-épico de uma spec no GitHub (corpo com links para spec, plan e tasks, checklist das tasks, labels), marca tasks e fecha a Issue. Use quando uma spec é aprovada, quando uma task termina ou quando a spec acaba.
---

> English: [SKILL.en.md](SKILL.en.md)

# Issue-épico

Regras: constitution, "Rastreamento de trabalho via Issues" e "Idioma" (Issue em inglês).

A Issue-épico de uma spec é criada e fechada sem depender de pedido. Qualquer outra Issue, ou
editar uma Issue além de criar e fechar a épico, só com pedido.

## Criar (quando a spec é aprovada)

1. **Título**: `Spec NN-NNN: <nome em inglês>`.
2. **Corpo**, em inglês:
   - uma linha dizendo que é a Issue-épico da spec (aprovada);
   - um parágrafo com o resumo da spec;
   - links para `spec.md`, `plan.md` e `tasks.md` (no branch onde estão);
   - `## Tasks (tasks.md)`: um item de checklist por linha do `tasks.md`, `- [ ] T001 <resumo>`.
3. **Labels**: o tipo do trabalho (mesma taxonomia dos commits: `docs`, `feat`...) e o label da
   iteração (`iteration-N`, mesmo `NN` da pasta da spec). Labels próprios do projeto:
   `processo/issues.md` do projeto.
4. **Registrar o número** na spec (`**Issue:** #N`) e no `tasks.md` (linha "Issue-épico" e
   coluna Issue), no mesmo commit em que a spec é marcada como aprovada.

## Manter

- **Task concluída**: riscar no `tasks.md` (na PR que a resolve) e marcar o item na Issue
  quando pedirem.
- **Task nova no `tasks.md`**: acrescentar o item no checklist, na mesma posição.
- Editar o corpo lendo o atual primeiro e mudando só a linha certa, para não apagar o que outra
  pessoa escreveu.

## Fechar

- A PR que conclui a spec traz `Closes #N`; ou a Issue é fechada como concluída quando todos os
  itens estão marcados.
- Avisar, ao terminar, o que foi mudado na Issue: o GitHub não atualiza a página aberta.
