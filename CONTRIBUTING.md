# Contribuire

Grazie per l'interesse. Dot Launcher è un progetto personale in Java Android **senza librerie esterne**: meglio non aggiungerne.

## Compilare

```
./gradlew assembleDebug      # APK di prova in app/build/outputs/apk/debug
./gradlew testDebugUnitTest  # test sulla logica pura
```

Servono JDK 17 e l'Android SDK 34. Il progetto usa minSdk 26 e targetSdk 34.

## Proporre una modifica

1. Apri una issue per un'idea grande, oppure una pull request direttamente per una correzione piccola.
2. Lavora su un ramo a parte, non su `main`.
3. Ogni pull request produce una **pre-release di prova** (`prova-2.0.N`) con l'APK da installare e provare. Il riepilogo di Lint, PMD, CPD e SpotBugs è nelle note della pre-release.
4. Su `main` si unisce solo dopo la prova sul telefono: ogni unione pubblica la versione ufficiale.

## Stile

- Testi visibili all'utente con `T.t("Italiano")` e la traduzione inglese in `T.java`.
- Niente codice morto: se un pezzo non serve più, si toglie.
- Preferire funzioni brevi; la logica senza Android va in classi testabili (vedi `SearchTools` e `SearchToolsTest`).

## Firma delle release

Le release ufficiali richiedono i segreti `KEYSTORE_B64` e `KEYSTORE_PASSWORD`. Le build di prova delle pull request usano una chiave temporanea.
