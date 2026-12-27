package dev.codex.gtaliketeleport.network;

import dev.codex.gtaliketeleport.DimensionIds;
import dev.codex.gtaliketeleport.network.GtaLikeTeleportNetworkPayloads.*;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public final class GtaLikeTeleportClientNetworking {
    private GtaLikeTeleportClientNetworking() {
    }

    public static void handleStartTeleport(final StartServerTeleportPayload payload, final IPayloadContext context) {
        context.enqueueWork(() -> {
            dev.codex.gtaliketeleport.client.GtaLikeTeleportClient.handleServerTeleportRequest(payload);
        });
    }

    public static boolean isServerSideTeleportAvailable() {
        Minecraft client = Minecraft.getInstance();
        if (client.getConnection() == null) {
            return true;
        }
        if (client.hasSingleplayerServer()) {
            return true;
        }
        return true;
    }

    public static void sendServerTeleportAck(long requestId) {
        sendToServerQuietly(new ServerTeleportAckPayload(requestId));
    }

    public static void sendBypassNextServerTeleport() {
        sendToServerQuietly(new BypassNextServerTeleportPayload());
    }

    // On a server without this mod the channels are optional and never
    // negotiated, so sendToServer throws UnsupportedOperationException.
    // The transition itself is client-side, so dropping these packets is safe.
    private static void sendToServerQuietly(CustomPacketPayload payload) {
        try {
            PacketDistributor.sendToServer(payload);
        } catch (UnsupportedOperationException ignored) {
        }
    }

    public static Vec3 targetFeet(StartServerTeleportPayload payload) {
        return new Vec3(payload.x(), payload.y(), payload.z());
    }

    public static String targetDimensionId(StartServerTeleportPayload payload) {
        String dimension = payload.dimension();
        return DimensionIds.normalize(dimension);
    }
}
