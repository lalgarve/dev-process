---
name: manual-verification
description: Escreve um roteiro de verificação manual com comandos prontos para colar, do zero até o resultado esperado, e roda o roteiro antes de entregar. Use ao fechar uma task de código, num critério de aceite manual ou na descrição de uma PR.
---

> English: [SKILL.en.md](SKILL.en.md)

# Verificação manual

Regras: constitution, "Verificação manual: comandos prontos para copiar" e "Testes exigem a
infraestrutura de pé".

## O roteiro, nesta ordem

1. **Subir o ambiente**: um bloco de comandos a partir da raiz do repositório, com o ambiente
   explícito.
   - Só os serviços que a verificação usa.
   - Reconstruir a imagem sempre que o código mudou (ex.: `docker compose up --build`), para não
     testar a versão antiga.
   - Limpar o estado anterior quando ele atrapalha (ex.: `docker compose down -v` antes).
2. **Os comandos da verificação** (requisição, consulta, script) com os valores reais já
   preenchidos: portas, chaves, corpo. Nada de `<preencher>`.
3. **O resultado esperado de cada comando**, logo abaixo dele: status, trecho da resposta, linhas
   da consulta. Quem verifica compara sem interpretar.
4. **Derrubar o ambiente**, quando a verificação deixa estado.

Cada comando num bloco próprio, para poder copiar um de cada vez.

## Antes de entregar

- Rodar o roteiro inteiro, do zero, quando o ambiente permite. Erro no roteiro aparece para
  quem escreve, não para quem verifica.
- O que não deu para rodar vai para o `Registro` do `tasks.md`, com o motivo.
- A sequência de subida do projeto está no `processo/ambiente-de-teste.md` do projeto e no
  `README.md`.
