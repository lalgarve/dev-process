# dev-process

> English: [README.en.md](README.en.md)

Processo de desenvolvimento orientado a especificação (Spec-Driven Development) para o Claude
Code, reutilizável entre projetos e versionado: cada projeto fixa a versão que usa.

O repositório reúne:

- **Constitution agnóstica** (`constitution/`): os princípios do processo, o quê e por quê.
- **Skills do processo** (`skills/`): o passo a passo para cumprir a constitution. Uma skill não
  cria obrigação nova; a obrigação está na constitution.
- **Check de Checkstyle de given/when/then** (`checkstyle-checks/`): módulo Java publicado no
  Maven Central.

Ainda em construção: o esqueleto existe, o conteúdo chega aos poucos (spec 05-067 do
[`jogo-acoes`](https://github.com/lalgarve/jogo-acoes)).

## Instalação

```
/plugin install dev-process --marketplace lalgarve/dev-process
```

## Publicação do check

Publicar é só criar a tag `checkstyle-checks-v<versão>` (ex.: `checkstyle-checks-v0.1.0`) no
`main`. O workflow `release.yml` tira a versão da tag, ajusta o `pom.xml` só durante a execução
(no repositório ele fica sempre em `-SNAPSHOT`), assina e envia ao Central. O envio para em
"validated": a publicação é confirmada à mão em
<https://central.sonatype.com/publishing/deployments>.

## Convenções

- **Duas línguas.** Cada skill tem o `SKILL.md` em português (o que o Claude Code carrega), com
  um link no topo para o `SKILL.en.md` em inglês, na mesma pasta. Toda mudança atualiza os dois
  no mesmo commit.
- **Nomes em inglês.** Nome de skill, de plugin e de repositório é identificador e vira comando
  (`/dev-process:<skill>`), por isso fica em inglês, mesmo com o conteúdo em português.

## Licença

[Apache-2.0](LICENSE). O conteúdo adaptado de outros projetos e a licença de cada um estão no
[`NOTICE`](NOTICE).
