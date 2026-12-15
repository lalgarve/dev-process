---
name: validate-mermaid
description: Validates Mermaid diagrams by actually rendering the new or changed blocks with mermaid-cli, instead of checking the syntax by eye. Use after writing or changing a mermaid block in Markdown.
---

> Português: [SKILL.md](SKILL.md)

# Validate Mermaid

Rule: constitution, "Diagramas Mermaid: validar a renderização de verdade".

## Step by step

1. **Extract each new or changed ` ```mermaid ` block** into a `.mmd` file in a temporary
   directory.
2. **Render with the real engine**, the same one GitHub uses:

   ```bash
   npx -y @mermaid-js/mermaid-cli -i diagram.mmd -o diagram.svg
   ```

   Running as root (container, cloud session), headless Chromium only starts without the sandbox:

   ```bash
   echo '{"args": ["--no-sandbox", "--disable-setuid-sandbox"]}' > puppeteer.json
   npx -y @mermaid-js/mermaid-cli -p puppeteer.json -i diagram.mmd -o diagram.svg
   ```

3. **Rendering error**: bisect against the engine (remove half the diagram, render, repeat)
   instead of guessing from the message. The cause is often something else: in a real case it was
   a `;` inside a `Note` text, not the `->` arrow that looked like the obvious suspect.
4. **Only call it done** when every new or changed block renders.
