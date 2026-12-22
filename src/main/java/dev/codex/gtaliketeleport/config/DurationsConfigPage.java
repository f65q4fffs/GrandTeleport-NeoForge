package dev.codex.gtaliketeleport.config;

import dev.codex.gtaliketeleport.GtaLikeTeleportConfig;
import dev.codex.gtaliketeleport.widget.SingleValueSlider;
import net.minecraft.network.chat.Component;

public final class DurationsConfigPage {
    private DurationsConfigPage() {
    }

    public static void build(ConfigPageContext ctx) {
        ctx.addSectionHeader(
                Component.translatable("gtalike_teleport.config.page.zoom2"),
                Component.translatable("gtalike_teleport.config.durations.desc")
        );

        SingleValueSlider speedSlider = new SingleValueSlider(
                ctx.x(), ctx.y(), ctx.width(),
                Component.translatable("gtalike_teleport.option.sequence_speed"),
                GtaLikeTeleportConfig.getSequenceSpeedMultiplier(),
                GtaLikeTeleportConfig.getMinSequenceSpeed(),
                GtaLikeTeleportConfig.getMaxSequenceSpeed(),
                0.1D,
                false,
                "x",
                GtaLikeTeleportConfig::setSequenceSpeedMultiplier
        );
        ctx.addWidget(speedSlider);
        ctx.space(SingleValueSlider.HEIGHT + 6);

        SingleValueSlider chunkDelaySlider = new SingleValueSlider(
                ctx.x(), ctx.y(), ctx.width(),
                Component.translatable("gtalike_teleport.option.chunk_load_delay"),
                GtaLikeTeleportConfig.getChunkLoadDelayTicks(),
                GtaLikeTeleportConfig.getMinChunkLoadDelayTicks(),
                GtaLikeTeleportConfig.getMaxChunkLoadDelayTicks(),
                1.0D,
                true,
                "t",
                value -> GtaLikeTeleportConfig.setChunkLoadDelayTicks((int) Math.round(value))
        );
        chunkDelaySlider.setTooltip(net.minecraft.client.gui.components.Tooltip.create(
                Component.translatable("gtalike_teleport.tooltip.chunk_load_delay")
        ));
        ctx.addWidget(chunkDelaySlider);
        ctx.space(SingleValueSlider.HEIGHT + 8);

        int[] outTicks = GtaLikeTeleportConfig.getZoomOutStageTicks();
        int[] inTicks = GtaLikeTeleportConfig.getZoomInStageTicks();

        ctx.addLabeledNumberField(
                Component.translatable("gtalike_teleport.config.duration.out_1"),
                Integer.toString(outTicks[0]),
                Component.translatable("gtalike_teleport.tooltip.duration_ticks"),
                raw -> updateTick(true, 0, raw)
        );
        ctx.addLabeledNumberField(
                Component.translatable("gtalike_teleport.config.duration.out_2"),
                Integer.toString(outTicks[1]),
                Component.translatable("gtalike_teleport.tooltip.duration_ticks"),
                raw -> updateTick(true, 1, raw)
        );
        ctx.addLabeledNumberField(
                Component.translatable("gtalike_teleport.config.duration.out_3"),
                Integer.toString(outTicks[2]),
                Component.translatable("gtalike_teleport.tooltip.duration_ticks"),
                raw -> updateTick(true, 2, raw)
        );

        ctx.space(4);
        ctx.addLabeledNumberField(
                Component.translatable("gtalike_teleport.config.duration.in_1"),
                Integer.toString(inTicks[0]),
                Component.translatable("gtalike_teleport.tooltip.duration_ticks"),
                raw -> updateTick(false, 0, raw)
        );
        ctx.addLabeledNumberField(
                Component.translatable("gtalike_teleport.config.duration.in_2"),
                Integer.toString(inTicks[1]),
                Component.translatable("gtalike_teleport.tooltip.duration_ticks"),
                raw -> updateTick(false, 1, raw)
        );
        ctx.addLabeledNumberField(
                Component.translatable("gtalike_teleport.config.duration.in_3"),
                Integer.toString(inTicks[2]),
                Component.translatable("gtalike_teleport.tooltip.duration_ticks"),
                raw -> updateTick(false, 2, raw)
        );

        ctx.space(6);
        SingleValueSlider bodyHeight = new SingleValueSlider(
                ctx.x(), ctx.y(), ctx.width(),
                Component.translatable("gtalike_teleport.config.duration.body_height"),
                GtaLikeTeleportConfig.getBodyCameraHeight(),
                GtaLikeTeleportConfig.getMinBodyCameraHeight(),
                GtaLikeTeleportConfig.getMaxBodyCameraHeight(),
                0.1D,
                false,
                "m",
                GtaLikeTeleportConfig::setBodyCameraHeight
        );
        ctx.addWidget(bodyHeight);
        ctx.space(SingleValueSlider.HEIGHT + 6);

        SingleValueSlider stageGlideHeight = new SingleValueSlider(
                ctx.x(), ctx.y(), ctx.width(),
                Component.translatable("gtalike_teleport.config.duration.glide_height"),
                GtaLikeTeleportConfig.getZoomStageGlideHeight(),
                GtaLikeTeleportConfig.getMinZoomStageGlideHeight(),
                GtaLikeTeleportConfig.getMaxZoomStageGlideHeight(),
                0.1D,
                false,
                "m",
                GtaLikeTeleportConfig::setZoomStageGlideHeight
        );
        ctx.addWidget(stageGlideHeight);
        ctx.space(SingleValueSlider.HEIGHT + 6);

        ctx.addLabeledNumberField(
                Component.translatable("gtalike_teleport.config.duration.glide_ticks"),
                Integer.toString(GtaLikeTeleportConfig.getZoomStageGlideTicks()),
                Component.translatable("gtalike_teleport.tooltip.duration_ticks"),
                raw -> {
                    Integer parsed = tryParseInt(raw);
                    if (parsed != null) {
                        GtaLikeTeleportConfig.setZoomStageGlideTicks(parsed);
                    }
                }
        );

        ctx.addLabeledNumberField(
                Component.translatable("gtalike_teleport.config.duration.hide_player_ticks"),
                Integer.toString(GtaLikeTeleportConfig.getLocalPlayerHideTicks()),
                Component.translatable("gtalike_teleport.tooltip.hide_player_ticks"),
                raw -> {
                    Integer parsed = tryParseInt(raw);
                    if (parsed != null) {
                        GtaLikeTeleportConfig.setLocalPlayerHideTicks(parsed);
                    }
                }
        );
    }

    public static void reset() {
        int[] defaults = GtaLikeTeleportConfig.getDefaultStageTicks();
        GtaLikeTeleportConfig.setZoomStageTicks(defaults, defaults);
        GtaLikeTeleportConfig.setZoomStageGlideHeight(GtaLikeTeleportConfig.getDefaultZoomStageGlideHeight());
        GtaLikeTeleportConfig.setZoomStageGlideTicks(GtaLikeTeleportConfig.getDefaultZoomStageGlideTicks());
        GtaLikeTeleportConfig.setBodyCameraHeight(GtaLikeTeleportConfig.getDefaultBodyCameraHeight());
        GtaLikeTeleportConfig.setBodyGlideHeight(GtaLikeTeleportConfig.getDefaultBodyGlideHeight());
        GtaLikeTeleportConfig.setBodyGlideTicks(GtaLikeTeleportConfig.getDefaultBodyGlideTicks());
        GtaLikeTeleportConfig.setLocalPlayerHideTicks(GtaLikeTeleportConfig.getDefaultLocalPlayerHideTicks());
        GtaLikeTeleportConfig.setSequenceSpeedMultiplier(GtaLikeTeleportConfig.getDefaultSequenceSpeed());
        GtaLikeTeleportConfig.setChunkLoadDelayTicks(GtaLikeTeleportConfig.getDefaultChunkLoadDelayTicks());
    }

    private static void updateTick(boolean zoomOut, int index, String raw) {
        Integer parsed = tryParseInt(raw);
        if (parsed == null) {
            return;
        }
        int[] out = GtaLikeTeleportConfig.getZoomOutStageTicks();
        int[] in = GtaLikeTeleportConfig.getZoomInStageTicks();
        if (zoomOut) {
            out[index] = parsed;
        } else {
            in[index] = parsed;
        }
        GtaLikeTeleportConfig.setZoomStageTicks(out, in);
    }

    private static Integer tryParseInt(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        try {
            return Integer.parseInt(raw.strip());
        } catch (NumberFormatException ignored) {
            return null;
        }
    }
}
