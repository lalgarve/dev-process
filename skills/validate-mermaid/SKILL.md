---
name: validate-mermaid
description: Valida diagramas Mermaid renderizando de verdade os blocos novos ou alterados com o mermaid-cli, em vez de conferir a sintaxe de cabeça. Use depois de escrever ou alterar um bloco mermaid em Markdown.
---

> English: [SKILL.en.md](SKILL.en.md)

# Validar Mermaid

Regra: constitution, "Diagramas Mermaid: validar a renderização de verdade".

## Passo a passo

1. **Extrair cada bloco ` ```mermaid ` novo ou alterado** para um arquivo `.mmd` num diretório
   temporário.
2. **Renderizar com o motor real**, o mesmo que o GitHub usa:

   ```bash
   npx -y @mermaid-js/mermaid-cli -i diagrama.mmd -o diagrama.svg
   ```

   Rodando como root (container, sessão na nuvem), o Chromium headless só sobe sem sandbox:

   ```bash
   echo '{"args": ["--no-sandbox", "--disable-setuid-sandbox"]}' > puppeteer.json
   npx -y @mermaid-js/mermaid-cli -p puppeteer.json -i diagrama.mmd -o diagrama.svg
   ```

3. **Erro de renderização**: bisseccionar contra o motor (tirar metade do diagrama, renderizar,
   repetir) em vez de adivinhar pela mensagem. A causa costuma ser outra: num caso real era um `;`
   dentro do texto de uma `Note`, não a seta `->` que parecia a suspeita óbvia.
4. **Só considerar pronto** quando todos os blocos novos ou alterados renderizam.
