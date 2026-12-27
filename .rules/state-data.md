# .rules/state-data.md

## Contraintes État & Réseau
- Persistance locale : `grand_teleport.properties` via `FMLPaths` dans `GtaLikeTeleportConfig.java` (pas d'ORM ni DB : `[INCONNU]`).
- **NE PAS** faire confiance aux valeurs numériques brutes : utiliser `tryParseInt`, `readClampedInt`, `readClampedDouble` et vérifier `Double.isFinite` côté client.
- Payloads : `CustomPacketPayload` / `StreamCodec` dans `src/main/java/dev/codex/gtaliketeleport/network/`.
- Sécurité réseau :
  - Côté client (`GtaLikeTeleportClient.handleServerTeleportRequest`) : valider `requestId > 0`, anti-doublon (`lastHandledServerRequestId`), coordonnées finies (`Double.isFinite`) et joueur vivant.
  - Côté serveur (`GtaLikeTeleportServer.handleTeleportAck`) : vérifier l'UUID propriétaire (`ServerPlayer`).
- Registrar réseau dans `GtaLikeTeleport.java` : `event.registrar(MOD_ID).versioned("1.0.0").optional()` (PR #11 fusionnée — permet à un client seul de rejoindre un serveur NeoForge sans le mod ; `GtaLikeTeleportClientNetworking.sendToServerQuietly` ignore `UnsupportedOperationException`).

## Pattern Modèle (Few-Shot)
```java
    public static void handleTeleportAck(final ServerTeleportAckPayload payload, final IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                dev.codex.gtaliketeleport.GtaLikeTeleportServer.handleTeleportAck(player, payload.requestId());
            }
        });
    }

    public static void handleBypassNextServerTeleport(final BypassNextServerTeleportPayload payload, final IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                dev.codex.gtaliketeleport.GtaLikeTeleportServer.markNextServerTeleportBypassed(player);
            }
        });
    }
```

## Auto-Maintenance
1. Mets à jour cette fiche si un payload, une clé de config, une borne de clamp ou une règle de validation évolue pendant la tâche.
2. Documente tout bug réseau/désync/corruption de config corrigé avec sa règle de non-régression.
3. Enregistre toute nouvelle fiche `.rules/` créée dans `CONTEXT.md`.
