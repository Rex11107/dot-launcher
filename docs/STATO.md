# Stato del progetto

> Memoria del progetto. Progetti la legge all'inizio di ogni lavoro e la
> aggiorna alla fine. Frasi brevi. Niente segreti.

Ultimo aggiornamento: 2026-12-02

## A cosa serve
Launcher Android minimale in stile dot-matrix, scritto in Java senza librerie esterne. Home a puntini con widget, ricerca, sveglia e sfondi animati.

## Stato attuale
- Versione ufficiale 2.0.107 su forgejo/main.
- Funzioni complete: widget a puntini, cassetto a sezioni, ricerca universale, pagina sinistra con IA, anello fotocamera, barra del volume, sfondi animati, Dot Sveglia.
- Test JUnit sulla logica di ricerca (SearchToolsTest).
- Build e release su GitHub Actions; forgejo è il remote di lavoro, github il mirror.

## Come si lavora
- Avvio in sviluppo: `./gradlew assembleDebug`
- Verifica veloce: `./gradlew testDebugUnitTest`
- Test completi: `./gradlew testDebugUnitTest`
- Build di release: `./gradlew assembleRelease` (serve la chiave di firma personale)

## Decisioni prese
| Data | Decisione | Perché |
|---|---|---|
| da verificare | Java Android senza librerie esterne | progetto personale, meglio non aggiungerne |
| 2.0.105 | Release ufficiale solo con la chiave di firma personale | una chiave diversa non si installa sopra la precedente |
| 2026-12-02 | Lavoro solo su forgejo, github è mirror | server in casa, GitHub non raggiungibile da qui |

## Problemi aperti
- La CI gira su GitHub Actions: da verificare come il mirror Forgejo→GitHub aggiorna main e le release.

## Prossimi passi
1. Verificare che il mirror Forgejo→GitHub funzioni dopo il passaggio a forgejo.

## Registro delle sessioni
- 2026-12-02: creato docs/STATO.md dal modello.
