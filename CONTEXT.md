# CONTEXT.md

Document principal et routeur de contexte pour **Grand Teleport (NeoForge 1.21.1)** (`gtalike_teleport`, NeoForge `21.1.234`, Java `21`, Gradle `9.2.1`).
Zéro suppositions : s'en tenir aux chemins, versions et règles ci-dessous.

## Cartographie des fiches `.rules/`
- `.rules/ui-styling.md` : Écrans `Screen`/`GuiGraphics`, pages `*ConfigPage`, widgets, localisation (`lang/*.json`), isolation `Dist.CLIENT`.
- `.rules/state-data.md` : `GtaLikeTeleportConfig` (`grand_teleport.properties`), payloads réseau `CustomPacketPayload`, validation serveur/client.
- `.rules/workflow-rules.md` : Commandes Gradle (`runClient`, `runServer`, `build`), publication Modrinth/CurseForge, mixins early-loading, interdictions strictes.

## Protocole d'Auto-Maintenance
Avant chaque tâche, lis la fiche `.rules/` correspondante. Si tu découvres une convention non documentée, un bug récurrent ou une nouvelle brique technique, mets à jour toi-même la fiche concernée ou crée un nouveau fichier dans `.rules/` en l'enregistrant dans ce fichier `CONTEXT.md`.

---

## Règles de gouvernance du projet
- **Chirurgical & modulaire** : modifications ciblées, découper les fichiers volumineux quand c'est utile pour rester facilement maintenable par des agents IA.
- **Dépendances** : ne jamais inventer, ajouter ou installer de dépendance sans validation explicite.
- **Validation** : toujours diagnostiquer et obtenir la validation explicite de l'utilisateur avant de modifier du code.
- **Internationalisation** : toutes les chaînes UI passent par `Component.translatable()` et doivent être maintenues dans les **12 langues** (`de_de`, `en_us`, `es_es`, `fr_fr`, `it_it`, `ja_jp`, `ko_kr`, `pl_pl`, `pt_br`, `ru_ru`, `zh_cn`, `zh_tw` — `138` clés chacune).
- **Git & auteur** : ne jamais `git commit` / `git push` sans accord explicite ; toujours utiliser `f65q4fffs` / `ifrsh7binks@protonmail.ch`.
- **Politique de branches** :
  - `main` : dernière version stable prête pour la production pour la version Minecraft la plus récente.
  - `develop/<mc-version>` : développement actif, alphas/bêtas (`vneoforge-X.Y.Z-alpha.N` / `vneoforge-X.Y.Z-beta.N`).
  - `mc/<mc-version>` : archives historiques gelées des anciennes versions Minecraft (uniquement correctifs critiques, reportés par `cherry-pick`).
  - `feature/<nom>` : branches temporaires courtes créées depuis `develop/<mc-version>`.
- **Release & CI/CD** :
  - `mod_version` dans `gradle.properties` doit rester un **SemVer pur** (ex. `1.0.2`) ; le préfixe `neoforge-` est ajouté uniquement pour le JAR, les tags et les publications Modrinth/CurseForge.
  - Format des tags Git multi-versions : `v<mc-version>-neoforge-<semver>` (ex. `v1.21.4-neoforge-1.0.0`, `v1.21.4-neoforge-1.0.0-beta.1`).
  - Avant chaque release : mettre à jour `CHANGELOG.md` (Markdown bilingue EN/FR) et `CHANGELOG_CURSEFORGE.html` (HTML bilingue EN/FR, version courante uniquement).
  - Workflow `.github/workflows/publish.yml` : déclenché sur tag `v*` ou manuellement via `workflow_dispatch` (`target`: `all` | `modrinth` | `curseforge`).
- **Fin de session** : ne jamais terminer de manière autonome. Quand l'utilisateur le demande, rédiger le résumé final en **texte brut uniquement** (aucun markdown, un seul bloc continu).

---

## Roadmap

### ✅ En place
- **Portage initial NeoForge 1.21.1** (`neoforge-1.0.0` / `neoforge-1.0.1`) : structure Gradle, payloads réseau, logique caméra/interpolation, masquage nuages/joueur, compatibilité Waystones & JourneyMap, packs sons GTA V (3 modes : `gta` / `default` / `off`), CI/CD GitHub Actions.
- **Release `neoforge-1.0.2` (publiée sur GitHub, Modrinth et CurseForge)** :
  - Fix SemVer `neoforge.mods.toml` (`1.0.2` pur, préfixe `neoforge-` réservé à la publication — Issues #4, #9, #10 / PR #5).
  - Fix crash serveur dédié (isolation client dans `GtaLikeTeleportClientEntry` — Issue #8).
  - Smooth Zoom par dimension (PR #7), `moddedTeleportCommands` (fork `hennytechbenny`), touche skip (`Space`), slider `Sequence speed` (`0.5x–3.0x`), slider `Chunk load delay` (`0–100` ticks), option `Respawn transition`, anti X-Ray grotte, validation client des payloads serveur.
  - Refonte moderne et modulaire de `GtaLikeTeleportConfigScreen` (3 505 → 357 lignes, 5 pages dans `config/`).
  - 12 langues synchronisées (`138` clés chacune, PR #3 incluse).
  - Documentation & branding : `README.md` avec liens Modrinth/CurseForge + synchro `modrinthSyncBody`, nouvelle icône GTA VI (`256×256` dans `icon.png`, `logoFile` activé sur `main` depuis `ac93b7f`).
  - **PR #11 (`liCells`, fusionnée sur `main` — `823892a`)** : canaux réseau `.optional()` + `sendToServerQuietly` pour compatibilité client-only sur serveurs NeoForge sans le mod.
- **En cours** :
  - **Portage `1.21.4` (`develop/1.21.4`)** : NeoForge `21.4.161`, Parchment `2025.03.23` — compile et fonctionne en jeu (Sodium, Iris, Distant Horizons, Xaero).

### 🔄 À faire / En attente
- **Issue #1** : chunks manquants en cercle sous la caméra avec shaders (BSL v10.1.1).
- **Compatibilité Sable / Quark / Zeta** (commentaires sur l'Issue #4) : à investiguer si persistante sur `1.0.2`.
- **Compatibilité *Via Romana*** (suggestion CurseForge) : à vérifier.
- **Effet Shading de Caméra / VFX en pause** (*FX Satellite*, *shutter flash*, *vignette*, *scanlines*) : conservés en arrière-plan, masqués de l'UI.
