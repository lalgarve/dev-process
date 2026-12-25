---
name: sensitive-data
description: Hides sensitive or personal data (credentials, tokens, e-mails, documents, phone numbers) in logs, error messages, audit records and other outputs, handling the field at its source, never the finished text. Use when creating or changing a log, adding a field to hide, or fixing a leak found in review.
---

> Português: [SKILL.md](SKILL.md)

# Sensitive data

Rule: constitution, "Dados sensíveis fora das saídas".

The central decision: hide the data **where the code still knows what it is** (field, parameter,
type). In the finished text, all it can do is guess.

## Step by step

1. **List before coding**: each piece of data, the names of the fields and parameters that carry it,
   and the outputs it goes through (log, error response, audit, queue, metric). The same data usually
   has more than one name (`email`, `emails`, `recipientEmail`) and shows up inside other data (the URL
   that contains the token).
2. **Propose how to handle each one and wait for the ok**:
   - **omit**: credentials (password, token, session id, key) and any URL containing one, always;
   - **show in part**: personal data that helps an investigation (e.g. `joao@***`);
   - **keep**: only with the reason written down.
3. **Choose the place**, the first option that works:
   1. do not pass the data to the output;
   2. hide it by field or parameter name, before it becomes text;
   3. give the data its own type, whose `toString()` is already hidden.
4. **Keep a single list** of names and treatments. A new field is one line in the list and one test,
   with no new logic.
5. **When in doubt, omit**: if the parameter name is not available, the value does not go out.
6. **Limit the size** of what goes to the output. Truncation comes after hiding.

## Free text

Audit message, exception text, composed sentence: do not search for the data inside it with a regex.
Build the message without the data, or omit the whole text.

## Tests

For each field in the list, one case for each path that exists:

- as an argument and as a return value;
- inside another object and inside a list item;
- in the fallback path, when serialization fails: a `toString()` may show everything;
- an ordinary field next to it, which still shows up.

## Stop and ask

Any of these signs means the hiding is in the wrong place. Do not add one more exception:

- the code has to decide whether a text "looks like" an e-mail, a token or a document;
- the same fix comes back a second time, for another format of the same data;
- the new test is about what is **not** the data (an `@` that is not from an e-mail).

## Example

In `jogo-acoes` (finding APP-004), `token` and `httpSessionId` were omitted by field name: a short
list that needed no adjustment. The e-mail domain was hidden with a regex over the finished text. Then
came the quoted local part, the `@` that is not an e-mail and a stack overflow on a long text, each one
with more code. The right way was to handle the e-mail fields and cut at the last `@`.
