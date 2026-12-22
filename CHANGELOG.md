# Changelog

All NeoForge port versions use the `neoforge-` prefix to distinguish them from the original Fabric mod.

---

## neoforge-1.0.2-beta.1

### English

#### Added
- Per-dimension Smooth Zoom option for zoom-out and zoom-in phases (PR #7 by Baoshuo01).
- Configurable modded teleport commands (`moddedTeleportCommands`) intercepted on client when External Teleports is enabled (credits: hennytechbenny fork).
- Simplified Chinese (`zh_cn`, PR #3 by Baoshuo01) and 9 additional common languages (`de_de`, `es_es`, `it_it`, `ja_jp`, `ko_kr`, `pl_pl`, `pt_br`, `ru_ru`, `zh_tw`) — 12 languages total, 129 keys each.

#### Fixed
- NeoForge loader crash `Illegal version number specified neoforge-1.0.1` (Issues #4, #9, #10; PR #5 concept): `neoforge.mods.toml` now uses pure SemVer (`1.0.2-beta.1`) while keeping the `neoforge-` prefix for JAR/release naming.
- Dedicated server startup crash due to client-side `Screen` loading (Issue #8): isolated client entry point into `GtaLikeTeleportClientEntry`.

#### Changed
- Modernized and modularized the in-game config screen: left sidebar with item icons, scrollable content area, fixed footer, and clean per-page classes (General, Heights, Durations, Audio, Integrations).

### Français

#### Ajouts
- Option de zoom fluide (*Smooth Zoom*) par dimension pour le dézoom et le zoom (PR #7 par Baoshuo01).
- Liste configurable de commandes de téléportation moddées (`moddedTeleportCommands`) interceptées côté client si les téléportations externes sont actives (crédits : fork hennytechbenny).
- Chinois simplifié (`zh_cn`, PR #3 par Baoshuo01) et 9 autres langues courantes (`de_de`, `es_es`, `it_it`, `ja_jp`, `ko_kr`, `pl_pl`, `pt_br`, `ru_ru`, `zh_tw`) — 12 langues au total, 129 clés chacune.

#### Corrections
- Crash au chargement NeoForge `Illegal version number specified neoforge-1.0.1` (Issues #4, #9, #10 ; principe PR #5) : `neoforge.mods.toml` utilise désormais un SemVer pur (`1.0.2-beta.1`) tout en conservant le préfixe `neoforge-` pour le JAR et la release.
- Crash au démarrage sur serveur dédié dû au chargement de la classe client `Screen` (Issue #8) : isolation de l'initialisation client dans `GtaLikeTeleportClientEntry`.

#### Modifications
- Refonte moderne et modulaire de l'écran de configuration : barre latérale avec icônes, zone de contenu défilable, barre inférieure fixe et pages séparées (Général, Hauteurs, Durées, Audio, Intégrations).

---

## neoforge-1.0.1

### English

#### Added
- Three sound modes: GTA V, Default (Mod), and OFF (`/gtp sound gta|default|off`).
- GitHub Actions CI/CD pipeline for automatic Modrinth and CurseForge publishing (triggered by `v*` tags).

#### Fixed
- Config screen: readable IconButton labels, restored layout, dynamically recalculated toggle columns.
- Sounds: explicit separation between GTA V and default mod sound packs; fixed client config loading.
- Config button available from the NeoForge Mods menu and via `/gtp config`.

#### Changed
- Version naming: mandatory `neoforge-` prefix for all NeoForge port releases.

### Français

#### Ajouts
- Modes sons en 3 états : GTA V, Default (Mod) et OFF (`/gtp sound gta|default|off`).
- Pipeline CI/CD GitHub Actions pour publication automatique Modrinth et CurseForge (déclenchement par tag `v*`).

#### Corrections
- Écran de configuration : labels IconButton lisibles, layout restauré, colonnes toggle recalculées.
- Sons : séparation explicite des packs GTA V et sons par défaut du mod ; chargement config client corrigé.
- Bouton Config accessible depuis le menu Mods NeoForge et via `/gtp config`.

#### Modifications
- Nomenclature des versions : préfixe obligatoire `neoforge-` pour toutes les releases du port.

---

## neoforge-1.0.0

### English

#### Added
- Initial port of Grand Teleport (Fabric) to NeoForge 1.21.1.
- GTA V-style cinematic camera transition (zoom-out, flyover, landing).
- Waystones and JourneyMap compatibility; cloud and player model hiding during transitions.
- In-game config screen and `/gtp` commands.

### Français

#### Ajouts
- Port initial de Grand Teleport (Fabric) vers NeoForge 1.21.1.
- Transition caméra cinématique GTA V (zoom, survol, atterrissage).
- Compatibilité Waystones, JourneyMap, masquage nuages/joueur durant la transition.
- Écran de configuration in-game et commandes `/gtp`.