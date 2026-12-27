# Changelog

All NeoForge port versions use the `neoforge-` prefix to distinguish them from the original Fabric mod.

---

## 1.21.1-neoforge-1.0.3

### English

#### Fixed
- **Client-only multiplayer compatibility** (PR #11 — huge thanks to **liCells**!): network channels are now registered as `.optional()`, allowing players with Grand Teleport installed only on the client to join NeoForge servers without the mod (and preventing `UnsupportedOperationException` on finishing sends).

#### Changed
- Updated the in-game mod icon to the new GTA VI-inspired artwork (`256x256`) and enabled `logoFile` in `neoforge.mods.toml`.
- Added Modrinth & CurseForge download links to `README.md` with automatic Modrinth description sync.

### Français

#### Corrections
- **Compatibilité multijoueur client-only** (PR #11 — un grand merci à **liCells** !) : les canaux réseau sont désormais enregistrés en `.optional()`, permettant aux joueurs ayant Grand Teleport uniquement côté client de rejoindre des serveurs NeoForge sans le mod (et évitant l'`UnsupportedOperationException` à la fin des transitions).

#### Modifications
- Nouvelle icône en jeu inspirée de GTA VI (`256x256`) et activation de `logoFile` dans `neoforge.mods.toml`.
- Ajout des liens Modrinth et CurseForge dans `README.md` avec synchronisation automatique sur Modrinth.

---

## neoforge-1.0.2

### English

#### Added
- Per-dimension **Smooth Zoom** option for zoom-out and zoom-in phases (PR #7 by Baoshuo01).
- Configurable modded teleport commands (`moddedTeleportCommands`) intercepted on the client when External Teleports is enabled (inspired by hennytechbenny's fork).
- **Skip cinematic** keybind (`key.gtalike_teleport.skip`, default: **Space**, rebindable in Controls).
- Global **Sequence speed** slider (`0.5x–3.0x`) in the Durations tab.
- **Chunk load delay** slider (`0–100` ticks) in the Durations tab to wait for chunks after teleport before descending.
- Optional **Respawn transition** (plays the cinematic transition after respawning).
- **Cave ceiling clamp** (anti X-Ray) enabled by default to keep the camera below solid cave ceilings.
- Simplified Chinese (`zh_cn`, PR #3 by Baoshuo01) plus 9 additional languages (`de_de`, `es_es`, `it_it`, `ja_jp`, `ko_kr`, `pl_pl`, `pt_br`, `ru_ru`, `zh_tw`) — **12 languages total, 138 keys each**.

#### Fixed
- NeoForge loader crash `Illegal version number specified neoforge-1.0.1` (Issues #4, #9, #10; PR #5): `neoforge.mods.toml` now uses pure SemVer (`1.0.2`) while keeping the `neoforge-` prefix for JAR and release naming.
- Dedicated server startup crash due to client-side `Screen` loading (Issue #8): client-only registration and `IConfigScreenFactory` isolated in `GtaLikeTeleportClientEntry`.
- Added client-side validation for server teleport payloads (`requestId > 0`, duplicate rejection, finite coordinates).

#### Changed
- Modernized and modularized the in-game config screen: left sidebar with item icons, scrollable content area, fixed footer, and clean per-page classes (General, Heights, Durations, Audio, Integrations).

### Français

#### Ajouts
- Option **Smooth Zoom** (zoom fluide) par dimension pour le dézoom et le zoom (PR #7 par Baoshuo01).
- Liste configurable de commandes de téléportation moddées (`moddedTeleportCommands`) interceptées côté client si les téléportations externes sont actives (inspiré du fork hennytechbenny).
- Touche pour **passer la cinématique** (`key.gtalike_teleport.skip`, défaut : **Espace**, rebindable dans les Contrôles).
- Slider global **Vitesse de séquence** (`0.5x–3.0x`) dans l'onglet Durées.
- Slider **Délai chargement chunks** (`0–100` ticks) dans l'onglet Durées pour laisser les chunks charger après la téléportation avant la descente.
- Option **Transition au respawn** (joue la transition cinématique lors de la réapparition).
- **Anti X-Ray grotte** activé par défaut pour empêcher la caméra de traverser le plafond des grottes.
- Chinois simplifié (`zh_cn`, PR #3 par Baoshuo01) et 9 langues supplémentaires (`de_de`, `es_es`, `it_it`, `ja_jp`, `ko_kr`, `pl_pl`, `pt_br`, `ru_ru`, `zh_tw`) — **12 langues au total, 138 clés chacune**.

#### Corrections
- Crash au chargement NeoForge `Illegal version number specified neoforge-1.0.1` (Issues #4, #9, #10 ; PR #5) : `neoforge.mods.toml` utilise désormais un SemVer pur (`1.0.2`) tout en conservant le préfixe `neoforge-` pour le JAR et la release.
- Crash au démarrage sur serveur dédié dû au chargement de la classe client `Screen` (Issue #8) : initialisation client et `IConfigScreenFactory` isolées dans `GtaLikeTeleportClientEntry`.
- Validation côté client des paquets serveur de téléportation (`requestId > 0`, rejet des doublons, coordonnées finies).

#### Modifications
- Refonte moderne et modulaire de l'écran de configuration : barre latérale gauche à icônes, zone centrale défilable, barre inférieure fixe et pages séparées (Général, Hauteurs, Durées, Audio, Intégrations).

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
