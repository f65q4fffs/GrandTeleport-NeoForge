package dev.codex.gtaliketeleport.client;

import com.mojang.logging.LogUtils;
import dev.codex.gtaliketeleport.TeleportTransitionController;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

/**
 * Satellite-camera post-processing manager.
 * Paused on 1.21.4 (vanilla post-effect pipeline changed; GUI fallback remains available).
 */
public final class SatelliteCameraEffectManager {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final ResourceLocation POST_EFFECT_ID = ResourceLocation.fromNamespaceAndPath(
            "gtalike_teleport",
            "shaders/post/satellite_camera.json"
    );

    public enum State {
        IDLE,
        ACTIVE,
        FAILED
    }

    private static State state = State.IDLE;

    private SatelliteCameraEffectManager() {
    }

    public static State getState() {
        return state;
    }

    public static boolean isShaderActive() {
        return state == State.ACTIVE;
    }

    public static void begin(Minecraft client) {
        state = State.FAILED;
        LOGGER.debug("[Grand Teleport] Satellite post-effect disabled on 1.21.4 (using fallback)");
    }

    public static void end(Minecraft client) {
        state = State.IDLE;
    }

    public static void updateUniforms(Minecraft client, float tickProgress) {
        // Satellite post-effect is paused on 1.21.4.
    }

    public static float[] computeIntensities(float tickProgress) {
        return TeleportTransitionController.computeShaderIntensities(tickProgress);
    }
}
