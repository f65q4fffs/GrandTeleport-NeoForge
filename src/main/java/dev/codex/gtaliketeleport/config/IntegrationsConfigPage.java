package dev.codex.gtaliketeleport.config;

import dev.codex.gtaliketeleport.GtaLikeTeleportConfig;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;

public final class IntegrationsConfigPage {
    private IntegrationsConfigPage() {
    }

    public static void build(ConfigPageContext ctx) {
        ctx.addSectionHeader(
                Component.translatable("gtalike_teleport.config.others.title"),
                Component.translatable("gtalike_teleport.config.others.desc")
        );

        ctx.addToggleRow(
                Component.translatable("gtalike_teleport.option.vanilla_tp"),
                Component.translatable("gtalike_teleport.tooltip.vanilla_tp"),
                GtaLikeTeleportConfig.isVanillaTpEnabled(),
                GtaLikeTeleportConfig::setVanillaTpEnabled
        );

        ctx.addToggleRow(
                Component.translatable("gtalike_teleport.option.warp_plate"),
                Component.translatable("gtalike_teleport.tooltip.warp_plate"),
                GtaLikeTeleportConfig.isWarpPlateTransitionsEnabled(),
                GtaLikeTeleportConfig::setWarpPlateTransitionsEnabled
        );

        ctx.addToggleRow(
                Component.translatable("gtalike_teleport.option.external_teleport"),
                Component.translatable("gtalike_teleport.tooltip.external_teleport"),
                GtaLikeTeleportConfig.isExternalTeleportTransitionsEnabled(),
                GtaLikeTeleportConfig::setExternalTeleportTransitionsEnabled
        );

        ctx.addToggleRow(
                Component.translatable("gtalike_teleport.option.journeymap"),
                Component.translatable("gtalike_teleport.tooltip.journeymap"),
                GtaLikeTeleportConfig.isJourneyMapEnabled(),
                GtaLikeTeleportConfig::setJourneyMapEnabled
        );

        ctx.addToggleRow(
                Component.translatable("gtalike_teleport.option.portals"),
                Component.translatable("gtalike_teleport.tooltip.portals"),
                GtaLikeTeleportConfig.isPortalsEnabled(),
                GtaLikeTeleportConfig::setPortalsEnabled
        );

        ctx.addToggleRow(
                Component.translatable("gtalike_teleport.option.fallback_chunk_fade"),
                Component.translatable("gtalike_teleport.tooltip.fallback_chunk_fade"),
                GtaLikeTeleportConfig.isFallbackChunkFadeEnabled(),
                GtaLikeTeleportConfig::setFallbackChunkFadeEnabled
        );

        ctx.space(8);
        ctx.addSectionHeader(
                Component.translatable("gtalike_teleport.option.modded_commands"),
                Component.translatable("gtalike_teleport.tooltip.modded_commands")
        );

        int fieldY = ctx.y();
        int applyW = 68;
        int fieldW = Math.max(80, ctx.width() - applyW - 6);

        EditBox commandBox = new EditBox(
                ctx.font(), ctx.x(), fieldY, fieldW, 20,
                Component.translatable("gtalike_teleport.option.modded_commands")
        );
        commandBox.setMaxLength(512);
        commandBox.setValue(GtaLikeTeleportConfig.getModdedTeleportCommandsCsv());
        commandBox.setTooltip(Tooltip.create(Component.translatable("gtalike_teleport.tooltip.modded_commands")));
        ctx.addWidget(commandBox);

        Button applyButton = Button.builder(
                        Component.translatable("gtalike_teleport.config.layout_values_apply"),
                        b -> {
                            GtaLikeTeleportConfig.setModdedTeleportCommandsFromCsv(commandBox.getValue());
                            commandBox.setValue(GtaLikeTeleportConfig.getModdedTeleportCommandsCsv());
                        }
                )
                .bounds(ctx.x() + fieldW + 6, fieldY, applyW, 20)
                .build();
        ctx.addWidget(applyButton);

        ctx.space(26);
        ctx.addHint(Component.translatable("gtalike_teleport.config.modded_commands.hint"));
    }

    public static void reset() {
        GtaLikeTeleportConfig.setVanillaTpEnabled(true);
        GtaLikeTeleportConfig.setWarpPlateTransitionsEnabled(true);
        GtaLikeTeleportConfig.setExternalTeleportTransitionsEnabled(true);
        GtaLikeTeleportConfig.setJourneyMapEnabled(true);
        GtaLikeTeleportConfig.setPortalsEnabled(true);
        GtaLikeTeleportConfig.setFallbackChunkFadeEnabled(false);
        GtaLikeTeleportConfig.setModdedTeleportCommandsFromCsv(GtaLikeTeleportConfig.DEFAULT_MODDED_TELEPORT_COMMANDS);
    }
}
