# Stato del progetto

> Memoria del progetto. Progetti la legge all'inizio di ogni lavoro e la
> aggiorna alla fine. Frasi brevi. Niente segreti.

Ultimo aggiornamento: 2026-12-02

## A cosa serve
Launcher Android minimale in stile dot-matrix, scritto in Java senza librerie esterne. Home a puntini con widget, ricerca, sveglia e sfondi animati.

## Stato attuale
- Versione ufficiale 2.0.114 su forgejo/main.
- Funzioni complete: widget a puntini, cassetto a sezioni, ricerca universale, pagina sinistra con IA, anello fotocamera, barra del volume, sfondi animati, Dot Sveglia.
- Test JUnit sulla logica di ricerca (SearchToolsTest).
- I tag nascono su forgejo; GitHub Actions usa il tag per compilare e pubblicare la release. forgejo è il remote di lavoro, github il mirror.

## Come si lavora
- Avvio in sviluppo: `./gradlew assembleDebug`
- Verifica veloce: `./gradlew testDebugUnitTest`
- Test completi: `./gradlew testDebugUnitTest`
- Build di release: `./gradlew assembleRelease` (serve la chiave di firma personale)
- Pubblicare una release: in Forgejo, **Rilasci → Nuovo rilascio**, tag `v2.0.N` (N maggiore di 125 e maggiore dell'ultimo rilascio pubblicato), destinazione `main`.

## Decisioni prese
| Data | Decisione | Perché |
|---|---|---|
| da verificare | Java Android senza librerie esterne | progetto personale, meglio non aggiungerne |
| 2.0.105 | Release ufficiale solo con la chiave di firma personale | una chiave diversa non si installa sopra la precedente |
| 2026-12-02 | Lavoro solo su forgejo, github è mirror | server in casa, GitHub non raggiungibile da qui |
| 2026-12-02 | I tag nascono su forgejo, GitHub usa solo il tag | il mirror porta i tag su GitHub |
| 2026-12-02 | Primo rilascio con tag da forgejo ≥ 2.0.126 | il 2 dicembre i rilasci 2.0.115-122 creati su GitHub sono stati cancellati dal mirror; il telefono ha installato la 2.0.122 |

## Problemi aperti
- Da verificare che il mirror Forgejo→GitHub spinga anche i tag, non solo i branch.

## Prossimi passi
1. Dopo l'unione, verificare che un push su un ramo produca l'APK di prova come artifact.
2. Pubblicare il rilascio v2.0.126 da Forgejo e verificare che arrivi su GitHub e avvii la release.

## Registro delle sessioni
- 2026-12-02: creato docs/STATO.md dal modello.
- 2026-12-02: preparato il cambio del flusso di rilascio (tag da forgejo).
- 2026-12-02: build di prova installabile accanto all'app ufficiale (applicationIdSuffix `.prova`, nome "Dot Launcher prova", authority del provider con `${applicationId}`).
- 2026-12-02: merge di forgejo/main nel branch ci/tag-da-forgejo; soglia tag ≥ 2.0.126 con controllo sull'ultimo rilascio pubblicato; R8 attivo con -dontobfuscate.
