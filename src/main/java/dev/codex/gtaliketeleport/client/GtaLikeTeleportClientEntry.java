package dev.codex.gtaliketeleport.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.codex.gtaliketeleport.GtaLikeTeleport;
import dev.codex.gtaliketeleport.GtaLikeTeleportConfigScreen;
import dev.codex.gtaliketeleport.network.GtaLikeTeleportClientNetworking;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import org.lwjgl.glfw.GLFW;

@Mod(value = GtaLikeTeleport.MOD_ID, dist = Dist.CLIENT)
public final class GtaLikeTeleportClientEntry {
    public static final KeyMapping SKIP_TRANSITION_KEY = new KeyMapping(
            "key.gtalike_teleport.skip",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_SPACE,
            "key.categories.gtalike_teleport"
    );

    public GtaLikeTeleportClientEntry(IEventBus modEventBus, ModContainer modContainer) {
        GtaLikeTeleport.setClientTeleportHandler(GtaLikeTeleportClientNetworking::handleStartTeleport);
        modEventBus.addListener(this::clientSetup);
        modEventBus.addListener(this::registerKeyMappings);
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, (container, parent) -> new GtaLikeTeleportConfigScreen(parent));
    }

    private void registerKeyMappings(final RegisterKeyMappingsEvent event) {
        event.register(SKIP_TRANSITION_KEY);
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        GtaLikeTeleport.LOGGER.info("Grand Teleport Client Setup");
        GtaLikeTeleportClient.init();
        NeoForge.EVENT_BUS.register(GtaLikeTeleportClient.class);
    }
}
