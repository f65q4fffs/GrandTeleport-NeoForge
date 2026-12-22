package dev.codex.gtaliketeleport.config;

import dev.codex.gtaliketeleport.GtaLikeTeleportConfig;
import net.minecraft.network.chat.Component;

import java.util.Locale;

public final class GeneralConfigPage {
    private static final String[] PRESETS = {"classic", "fast", "slow"};

    private GeneralConfigPage() {
    }

    public static void build(ConfigPageContext ctx) {
        ctx.addSectionHeader(
                Component.translatable("gtalike_teleport.config.general.title"),
                Component.translatable("gtalike_teleport.config.general.desc")
        );

        ctx.addToggleRow(
                Component.translatable("gtalike_teleport.option.effect"),
                Component.translatable("gtalike_teleport.tooltip.effect"),
                GtaLikeTeleportConfig.isEffectEnabled(),
                GtaLikeTeleportConfig::setEffectEnabled
        );

        ctx.addToggleRow(
                Component.translatable("gtalike_teleport.option.movement"),
                Component.translatable("gtalike_teleport.tooltip.movement"),
                !GtaLikeTeleportConfig.isPlayerFreezeEnabled(),
                allowMovement -> GtaLikeTeleportConfig.setPlayerFreezeEnabled(!allowMovement)
        );

        ctx.addToggleRow(
                Component.translatable("gtalike_teleport.option.cross_dimension"),
                Component.translatable("gtalike_teleport.tooltip.cross_dimension"),
                GtaLikeTeleportConfig.isCrossDimensionTravelEnabled(),
                GtaLikeTeleportConfig::setCrossDimensionTravelEnabled
        );

        ctx.space(6);

        String currentPreset = normalizePreset(GtaLikeTeleportConfig.getTransitionPreset());
        Component presetDisplay = Component.literal(capitalize(currentPreset));
        ctx.addActionRow(
                Component.translatable("gtalike_teleport.option.preset", presetDisplay),
                presetDisplay,
                Component.translatable("gtalike_teleport.tooltip.preset"),
                () -> {
                    String next = nextPreset(currentPreset);
                    GtaLikeTeleportConfig.applyPreset(next);
                    ctx.rebuild();
                }
        );
    }

    public static void reset() {
        GtaLikeTeleportConfig.setEffectEnabled(true);
        GtaLikeTeleportConfig.setPlayerFreezeEnabled(true);
        GtaLikeTeleportConfig.setCrossDimensionTravelEnabled(false);
        GtaLikeTeleportConfig.applyPreset("classic");
    }

    private static String normalizePreset(String preset) {
        if (preset == null) {
            return "classic";
        }
        String lower = preset.toLowerCase(Locale.ROOT);
        for (String candidate : PRESETS) {
            if (candidate.equals(lower)) {
                return candidate;
            }
        }
        return "classic";
    }

    private static String nextPreset(String current) {
        for (int i = 0; i < PRESETS.length; i++) {
            if (PRESETS[i].equals(current)) {
                return PRESETS[(i + 1) % PRESETS.length];
            }
        }
        return "classic";
    }

    private static String capitalize(String value) {
        if (value.isEmpty()) {
            return value;
        }
        return value.substring(0, 1).toUpperCase(Locale.ROOT) + value.substring(1);
    }
}
