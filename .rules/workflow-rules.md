# .rules/workflow-rules.md

## Commandes & Interdictions Strictes
- Prérequis : JDK `21` (`JAVA_HOME` requis ; absent du `PATH` par défaut sur cette machine Windows).
- Build / Dev : `./gradlew build` (sortie `build/libs/GrandTeleport-NeoForge-1.21.1-neoforge-1.0.2.jar`), `./gradlew runClient`, `./gradlew runServer`, `./gradlew runGameTestServer`, `./gradlew runData`.
- `lint`, `typecheck`, tests unitaires, tests E2E : `[INCONNU]` (`compileTestJava NO-SOURCE`).
- **NE PAS** préfixer `mod_version` par `neoforge-` dans `gradle.properties` (SemVer strict requis par `neoforge.mods.toml`).
- **NE PAS** utiliser `ModList` dans `GtaLikeTeleportMixinPlugin.shouldApplyMixin()` : utiliser `LoadingModList`.
- **NE PAS** mettre de token en dur, exécuter `git commit`/`git push` sans accord explicite, ni ajouter de dépendance non validée.
- Git : auteur `f65q4fffs` / `ifrsh7binks@protonmail.ch` ; branches `main` / `develop/<mc-version>` / `mc/<mc-version>` / `feature/<nom>` ; tags `v<mc-version>-neoforge-<semver>` (voir `CONTEXT.md`).
- Publication (`.github/workflows/publish.yml`) :
  - Déclenchée sur tag `v*` ou manuellement via `workflow_dispatch` (`target`: `all` | `modrinth` | `curseforge`).
  - Exige `CHANGELOG.md` (Markdown bilingue EN/FR pour Modrinth) et `CHANGELOG_CURSEFORGE.html` (HTML bilingue EN/FR, version courante uniquement pour CurseForge).
  - Mettre à jour le tableau **Supported Versions / Versions supportées** de `README.md` à chaque nouvelle release ou nouvelle version Minecraft.
  - Exige les secrets GitHub `MODRINTH_TOKEN` (`CREATE_VERSION` + `PROJECT_WRITE` pour `modrinthSyncBody`) et `CURSEFORGE_TOKEN`.
  - `README.md` est synchronisé vers Modrinth via `modrinthSyncBody` (utiliser des URLs absolues GitHub pour `preview.gif` et `LICENSE`).
  - CurseForge exige `addModLoader('NeoForge')` et `addEnvironment('Client', 'Server')` (erreur API `1021` sinon).
  - Les tâches `modrinth` / `modrinthSyncBody` sont incompatibles avec le configuration cache Gradle (l'entrée de cache est ignorée automatiquement à l'exécution ; ne pas compter dessus).

## Pattern Modèle (Few-Shot)
```properties
# gradle.properties (SemVer pur ; préfixe neoforge- géré dans build.gradle)
mod_version=1.0.2
```

```java
// Journalisation standard (SLF4J/Log4j via GtaLikeTeleport.LOGGER)
GtaLikeTeleport.LOGGER.error("Failed to save Grand Teleport config to {}", configPath, exception);
```

## Auto-Maintenance
1. Mets à jour cette fiche si une commande Gradle, un prérequis CI/changelog, une règle de mixin ou une interdiction change pendant la tâche.
2. Documente tout bug de build, mixin ou publication corrigé avec sa règle de non-régression.
3. Enregistre toute nouvelle fiche `.rules/` créée dans `CONTEXT.md`.
