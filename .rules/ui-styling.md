# .rules/ui-styling.md

## Contraintes UI & Client
- **NE PAS** importer `net.minecraft.client.*`, `Screen`, `GtaLikeTeleportConfigScreen` ou `IConfigScreenFactory` dans `GtaLikeTeleport.java` (`RuntimeDistCleaner` crash sur serveur dédié).
- Enregistrer l'entrée client uniquement dans `src/main/java/dev/codex/gtaliketeleport/client/GtaLikeTeleportClientEntry.java` (`@Mod(value = GtaLikeTeleport.MOD_ID, dist = Dist.CLIENT)`), qui gère aussi `IConfigScreenFactory` et `RegisterKeyMappingsEvent` (`SKIP_TRANSITION_KEY`).
- Placer les pages de configuration dans `src/main/java/dev/codex/gtaliketeleport/config/*ConfigPage.java` et les widgets dans `src/main/java/dev/codex/gtaliketeleport/widget/`.
- **NE PAS** coder de chaînes UI en dur : utiliser `Component.translatable("gtalike_teleport....")` et maintenir les 12 fichiers `src/main/resources/assets/gtalike_teleport/lang/*.json` (138 clés chacun).
- VFX en pause (*FX Satellite*, *shutter flash*, *vignette*, *scanlines*) : conservés en arrière-plan, masqués de l'UI jusqu'à reprise explicite.
- CSS / frameworks web : `[INCONNU]` (UI native `Screen` / `GuiGraphics` / `AbstractWidget`).

## Pattern Modèle (Few-Shot)
```java
        ctx.addActionRow(
                Component.translatable("gtalike_teleport.option.sound_pack", packLabel),
                packLabel,
                Component.translatable("gtalike_teleport.tooltip.sound_pack"),
                () -> {
                    String next = switch (pack) {
                        case GtaLikeTeleportConfig.SOUND_PACK_GTA -> GtaLikeTeleportConfig.SOUND_PACK_DEFAULT;
                        case GtaLikeTeleportConfig.SOUND_PACK_DEFAULT -> GtaLikeTeleportConfig.SOUND_PACK_OFF;
                        default -> GtaLikeTeleportConfig.SOUND_PACK_GTA;
                    };
                    GtaLikeTeleportConfig.setSoundPack(next);
                    ctx.rebuild();
                }
        );
```

## Auto-Maintenance
1. Mets à jour cette fiche si une convention UI, un chemin de page/widget, une règle de localisation ou un piège `Dist.CLIENT` change pendant la tâche.
2. Documente tout bug UI/rendu corrigé avec sa règle de non-régression.
3. Enregistre toute nouvelle fiche `.rules/` créée dans `CONTEXT.md`.
