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
3. Ogni push su un ramo produce un **APK di prova** come artifact della build su GitHub Actions. L'APK di prova si installa come app separata **Dot Launcher prova** (applicationId `it.rex.dotlauncher.prova`), accanto all'app ufficiale. Il riepilogo di Lint è nel sommario della build; su rami diversi da `main` girano anche PMD, CPD e SpotBugs.
4. Su `main` si unisce solo dopo la prova sul telefono. La versione ufficiale si pubblica creando un tag `v*` su Forgejo.

## Stile

- Testi visibili all'utente con `T.t("Italiano")` e la traduzione inglese in `T.java`.
- Niente codice morto: se un pezzo non serve più, si toglie.
- Preferire funzioni brevi; la logica senza Android va in classi testabili (vedi `SearchTools` e `SearchToolsTest`).

## Pubblicare un rilascio

1. In Forgejo, apri **Rilasci → Nuovo rilascio**.
2. Scegli il tag `v2.0.N`, con `N` maggiore dell'ultimo numero pubblicato.
3. Scegli destinazione `main`.
4. Il mirror porta il tag su GitHub. GitHub Actions compila l'APK firmato e crea la release sul tag.

Le release ufficiali richiedono i segreti `KEYSTORE_B64` e `KEYSTORE_PASSWORD`. Le build di prova dei rami usano una chiave temporanea.
