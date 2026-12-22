package dev.codex.gtaliketeleport.client;

import dev.codex.gtaliketeleport.GtaLikeTeleport;
import dev.codex.gtaliketeleport.GtaLikeTeleportConfigScreen;
import dev.codex.gtaliketeleport.network.GtaLikeTeleportClientNetworking;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = GtaLikeTeleport.MOD_ID, dist = Dist.CLIENT)
public final class GtaLikeTeleportClientEntry {
    public GtaLikeTeleportClientEntry(IEventBus modEventBus, ModContainer modContainer) {
        GtaLikeTeleport.setClientTeleportHandler(GtaLikeTeleportClientNetworking::handleStartTeleport);
        modEventBus.addListener(this::clientSetup);
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, (container, parent) -> new GtaLikeTeleportConfigScreen(parent));
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        GtaLikeTeleport.LOGGER.info("Grand Teleport Client Setup");
        GtaLikeTeleportClient.init();
        NeoForge.EVENT_BUS.register(GtaLikeTeleportClient.class);
    }
}
