# Grand Teleport (NeoForge Port)

![Grand Teleport Preview](https://raw.githubusercontent.com/f65q4fffs/GrandTeleport-NeoForge/main/preview.gif)

## English

This project is an unofficial port of the original Fabric mod **Grand Teleport (GTP)** by **hookuru_** to the **NeoForge** ecosystem (**Minecraft 1.21.1** & **1.21.4**).

### Supported Versions

| Minecraft | Loader | Status | Latest | Branch |
| --- | --- | --- | --- | --- |
| **1.21.1** | NeoForge | Stable | `1.21.1-neoforge-1.0.3` | `mc/1.21.1` / `main` |
| **1.21.4** | NeoForge | Beta | `1.21.4-neoforge-1.0.0-beta.1` | `develop/1.21.4` |

Download the NeoForge port:
* Modrinth: [https://modrinth.com/mod/grandteleport-neoforge](https://modrinth.com/mod/grandteleport-neoforge)
* CurseForge: [https://www.curseforge.com/minecraft/mc-mods/grandteleport-neoforge](https://www.curseforge.com/minecraft/mc-mods/grandteleport-neoforge)

The original mod (for Fabric) can be found here:
* Modrinth: [https://modrinth.com/mod/gtp](https://modrinth.com/mod/gtp)
* GitHub: [https://github.com/hookuru/GrandTeleport](https://github.com/hookuru/GrandTeleport)

### Description

Grand Teleport adds a GTA V-style cinematic camera transition when teleporting in Minecraft.

When a player teleports (via `/tp`, `/teleport`, or other supported means), the camera detaches from the player, rises vertically into the clouds through several zoom stages, moves to the destination, and then descends onto the player's final position smoothly.

### Features

* Bird's-eye camera zoom/dezoom effect and flyover transitions.
* Optional per-dimension **Smooth Zoom** easing curves (Overworld, Nether, End).
* Configurable heights, stage durations, global **Sequence Speed** (`0.5x–3.0x`), and **Chunk Load Delay** (`0–100` ticks).
* Skip cinematic keybind (default: **Space**, rebindable in Controls).
* Optional **Respawn transition** and **Cave ceiling clamp** (anti X-Ray).
* Configurable modded teleport command interception (`home, spawn, back, rtp, tpa, tpahere, tpaccept, warp`).
* Modern sidebar config screen (accessible via Mods menu or `/gtp config`).
* Built-in sound modes: **GTA V**, **Default (Mod)**, and **OFF** (`/gtp sound gta|default|off`).
* Option to freeze the player (movement and camera rotation) during the transition.
* Inter-dimensional teleportation support + Waystones & JourneyMap compatibility.
* **12 languages included**: `en_us`, `fr_fr`, `zh_cn`, `zh_tw`, `es_es`, `de_de`, `pt_br`, `it_it`, `pl_pl`, `ru_ru`, `ja_jp`, `ko_kr`.
* Safe on **dedicated servers** & **client-only multiplayer** (optional network channels — works on NeoForge servers without the mod).

### Commands

* `/gtp on` or `/grandtp on` - Enable the transition.
* `/gtp off` or `/grandtp off` - Disable the transition.
* `/gtp status` or `/grandtp status` - Show the current mod status.
* `/gtp config` - Open the in-game configuration screen.
* `/gtp sound gta|default|off` - Switch sound mode.
* `/gtp player_freeze on|off|status` - Enable/disable/check the player freeze status during transitions.

### Credits and License

* **Original Author**: hookuru_ (original mod supervision, code, assets).
* **NeoForge Port**: [cfrsh](https://github.com/f65q4fffs).
* **Code License**: This port is distributed under the **MIT License**, in accordance with the original project.
* **Audio License**: Bundled custom sound effects are edited audio assets from ZapSplat under a paid Premium plan. They may not be extracted, redistributed, sold, or reused separately. See [LICENSE](https://github.com/f65q4fffs/GrandTeleport-NeoForge/blob/main/LICENSE) for details.

---

## Français

Ce projet est un portage non officiel du mod original **Grand Teleport (GTP)** de **hookuru_** pour l'écosystème **NeoForge** (**Minecraft 1.21.1** & **1.21.4**).

### Versions supportées

| Minecraft | Loader | Statut | Dernière | Branche |
| --- | --- | --- | --- | --- |
| **1.21.1** | NeoForge | Stable | `1.21.1-neoforge-1.0.3` | `mc/1.21.1` / `main` |
| **1.21.4** | NeoForge | Bêta | `1.21.4-neoforge-1.0.0-beta.1` | `develop/1.21.4` |

Télécharger le portage NeoForge :
* Modrinth : [https://modrinth.com/mod/grandteleport-neoforge](https://modrinth.com/mod/grandteleport-neoforge)
* CurseForge : [https://www.curseforge.com/minecraft/mc-mods/grandteleport-neoforge](https://www.curseforge.com/minecraft/mc-mods/grandteleport-neoforge)

Le mod d'origine (pour Fabric) peut être trouvé ici :
* Modrinth : [https://modrinth.com/mod/gtp](https://modrinth.com/mod/gtp)
* GitHub : [https://github.com/hookuru/GrandTeleport](https://github.com/hookuru/GrandTeleport)

### Description

Grand Teleport ajoute un effet de transition de caméra cinématique de style GTA V lors des téléportations dans Minecraft. 

Lorsque le joueur se téléporte (via `/tp`, `/teleport` ou d'autres moyens supportés), la caméra se détache du joueur, monte verticalement dans les nuages à travers plusieurs étapes de zoom, se déplace vers la destination, puis redescend sur la position finale du joueur de manière fluide.

### Fonctionnalités

* Effet cinématique de zoom/dézoom vertical et déplacement de caméra en vol d'oiseau.
* Option **Smooth Zoom** (zoom fluide) par dimension (Overworld, Nether, End).
* Hauteurs, durées des paliers, **Vitesse de séquence** globale (`0.5x–3.0x`) et **Délai chargement chunks** (`0–100` ticks) configurables.
* Touche pour **passer la cinématique** (défaut : **Espace**, modifiable dans les Contrôles).
* Options **Transition au respawn** et **Anti X-Ray grotte** (plafond de caméra en souterrain).
* Interception configurable des commandes de téléportation moddées (`home, spawn, back, rtp, tpa, tpahere, tpaccept, warp`).
* Écran de configuration moderne à barre latérale (menu Mods ou `/gtp config`).
* 3 modes audio : **GTA V**, **Défaut (Mod)** et **OFF** (`/gtp sound gta|default|off`).
* Option pour figer le joueur (mouvements et caméra) pendant la transition.
* Support inter-dimensionnel + compatibilité Waystones & JourneyMap.
* **12 langues incluses** : `en_us`, `fr_fr`, `zh_cn`, `zh_tw`, `es_es`, `de_de`, `pt_br`, `it_it`, `pl_pl`, `ru_ru`, `ja_jp`, `ko_kr`.
* Compatible **serveur dédié** & **multijoueur client-only** (canaux réseau optionnels — fonctionne sur un serveur NeoForge sans le mod).

### Commandes

* `/gtp on` ou `/grandtp on` - Activer la transition.
* `/gtp off` ou `/grandtp off` - Désactiver la transition.
* `/gtp status` ou `/grandtp status` - Afficher l'état actuel du mod.
* `/gtp config` - Ouvrir l'écran de configuration en jeu.
* `/gtp sound gta|default|off` - Changer le mode audio.
* `/gtp player_freeze on|off|status` - Activer/désactiver/vérifier le blocage du joueur pendant la transition.

### Crédits et Licence

* **Auteur Original** : hookuru_ (code original, supervision, assets).
* **Portage NeoForge** : [cfrsh](https://github.com/f65q4fffs).
* **Licence du code** : Ce portage est distribué sous la licence **MIT**, conformément au projet original.
* **Licence audio** : Les effets sonores personnalisés inclus sont des assets édités à partir de sons licenciés depuis ZapSplat sous un plan Premium. Ils ne peuvent pas être extraits, redistribués, vendus ou réutilisés séparément. Voir [LICENSE](https://github.com/f65q4fffs/GrandTeleport-NeoForge/blob/main/LICENSE) pour les détails.
