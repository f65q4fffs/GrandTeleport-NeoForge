package dev.codex.gtaliketeleport;

import dev.codex.gtaliketeleport.network.GtaLikeTeleportNetworkPayloads;
import dev.codex.gtaliketeleport.network.GtaLikeTeleportServerNetworking;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.function.BiConsumer;

@Mod(GtaLikeTeleport.MOD_ID)
public final class GtaLikeTeleport {
    public static final String MOD_ID = "gtalike_teleport";
    public static final Logger LOGGER = LogManager.getLogger("GrandTeleport");
    private static BiConsumer<GtaLikeTeleportNetworkPayloads.StartServerTeleportPayload, IPayloadContext> clientTeleportHandler = (payload, context) -> {};

    public GtaLikeTeleport(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("Initializing Grand Teleport (GTP) for NeoForge 1.21.1");

        // Register the common setup method
        modEventBus.addListener(this::commonSetup);

        // Register the network payload registration
        modEventBus.addListener(this::registerNetwork);

        // Register server-side event listener on NeoForge event bus
        NeoForge.EVENT_BUS.register(GtaLikeTeleportServer.class);
    }

    public static void setClientTeleportHandler(BiConsumer<GtaLikeTeleportNetworkPayloads.StartServerTeleportPayload, IPayloadContext> handler) {
        clientTeleportHandler = handler != null ? handler : (payload, context) -> {};
    }

    private void registerNetwork(final RegisterPayloadHandlersEvent event) {
        // Optional channels: a client-only install must still be able to join
        // servers that do not have this mod. Server-side teleport sync is
        // only negotiated when the server also has the mod installed.
        final PayloadRegistrar registrar = event.registrar(MOD_ID).versioned("1.0.0").optional();

        registrar.playToClient(
                GtaLikeTeleportNetworkPayloads.StartServerTeleportPayload.TYPE,
                GtaLikeTeleportNetworkPayloads.StartServerTeleportPayload.CODEC,
                (payload, context) -> clientTeleportHandler.accept(payload, context)
        );

        registrar.playToServer(
                GtaLikeTeleportNetworkPayloads.ServerTeleportAckPayload.TYPE,
                GtaLikeTeleportNetworkPayloads.ServerTeleportAckPayload.CODEC,
                GtaLikeTeleportServerNetworking::handleTeleportAck
        );

        registrar.playToServer(
                GtaLikeTeleportNetworkPayloads.BypassNextServerTeleportPayload.TYPE,
                GtaLikeTeleportNetworkPayloads.BypassNextServerTeleportPayload.CODEC,
                GtaLikeTeleportServerNetworking::handleBypassNextServerTeleport
        );
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Grand Teleport Common Setup");
        if (FMLEnvironment.dist == Dist.DEDICATED_SERVER) {
            GtaLikeTeleportConfig.load();
        }
    }
}
