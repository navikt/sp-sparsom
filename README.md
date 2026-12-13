# Sparsom
[![Bygg og deploy sparsom](https://github.com/navikt/sp-sparsom/actions/workflows/main-sparsom.yml/badge.svg)](https://github.com/navikt/sp-sparsom/actions)

Tar vare på aktivitetsloggen fra Spleis i OpenSearch, slik at det går an å se hva Spleis har gjort i en sak.

Imagene heter `sp-sparsom`, `sp-sparsom-api` og `sp-sparsom-opprydding` etter repoet, men Nais-applikasjonene heter av historiske grunner `sparsom`, `sparsom-api` og `sparsom-opprydding` og ikke det samme som imagene.

## Apper

| App | Hva den gjør |
|---|---|
| [sparsom](sp-sparsom) | Lagrer nye aktiviteter fra aktivitetsloggen i OpenSearch |
| [sparsom-api](api) | HTTP-API som henter aktivitetene for en person |
| [sparsom-opprydding](opprydding) | Sletter aktivitetene til testpersoner i dev |

## Integrasjoner

### sparsom

- **Mottar** nye aktiviteter fra aktivitetsloggen til Spleis på rapiden.
- **Lagrer** aktivitetene i OpenSearch.

### sparsom-api

- **Svarer** Speil og Spanner med aktivitetene for en person, eventuelt avgrenset til én vedtaksperiode.
- **Henter** aktivitetene fra OpenSearch.

### sparsom-opprydding

Kjører bare i dev.

- **Mottar** beskjed fra rapiden når en testperson skal slettes, for eksempel fra spleis-testdata.
- **Sletter** aktivitetene til personen i OpenSearch.

## Oppgradering av gradle wrapper
Finn nyeste versjon av gradle her: https://gradle.org/releases/

```./gradlew wrapper --gradle-version $gradleVersjon```

## Protip for å kjøre tester raskere
Finn filen .testcontainers.properties, ligger ofte på hjemmeområdet ditt eks:

```~/.testcontainers.properties```

legg til denne verdien

```testcontainers.reuse.enable=true```

## Henvendelser
Spørsmål knyttet til koden eller prosjektet kan stilles som issues her på GitHub.

### For NAV-ansatte
Interne henvendelser kan sendes via Slack i kanalen [#sykepenger-værsågod](https://nav-it.slack.com/archives/C019637N90X).
