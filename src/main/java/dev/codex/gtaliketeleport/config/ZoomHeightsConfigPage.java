package dev.codex.gtaliketeleport.config;

import dev.codex.gtaliketeleport.GtaLikeTeleportConfig;
import dev.codex.gtaliketeleport.GtaLikeTeleportConfig.ZoomDimension;
import dev.codex.gtaliketeleport.widget.DimensionIconButton;
import dev.codex.gtaliketeleport.widget.LinkLockButton;
import dev.codex.gtaliketeleport.widget.SingleValueSlider;
import dev.codex.gtaliketeleport.widget.StageHeightSlider;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ZoomHeightsConfigPage {
    private static final ResourceLocation OVERWORLD_ICON = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/grass_block_side.png");
    private static final ResourceLocation NETHER_ICON = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/netherrack.png");
    private static final ResourceLocation END_ICON = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/end_stone.png");

    private ZoomHeightsConfigPage() {
    }

    public static void build(ConfigPageContext ctx, ZoomDimension selectedDimension, java.util.function.Consumer<ZoomDimension> onSelectDimension) {
        ctx.addSectionHeader(
                Component.translatable("gtalike_teleport.config.page.zoom"),
                Component.translatable("gtalike_teleport.config.description")
        );

        // Dimension selector row + Link button
        int rowY = ctx.y();
        int dimBtnSize = 24;
        int gap = 6;
        DimensionIconButton overworldBtn = new DimensionIconButton(
                ctx.x(), rowY, dimBtnSize, dimBtnSize,
                new ItemStack(Items.GRASS_BLOCK), Component.literal("Overworld"), OVERWORLD_ICON,
                () -> onSelectDimension.accept(ZoomDimension.OVERWORLD)
        );
        overworldBtn.setSelected(selectedDimension == ZoomDimension.OVERWORLD);
        ctx.addWidget(overworldBtn);

        DimensionIconButton netherBtn = new DimensionIconButton(
                ctx.x() + dimBtnSize + gap, rowY, dimBtnSize, dimBtnSize,
                new ItemStack(Items.NETHERRACK), Component.literal("Nether"), NETHER_ICON,
                () -> onSelectDimension.accept(ZoomDimension.NETHER)
        );
        netherBtn.setSelected(selectedDimension == ZoomDimension.NETHER);
        ctx.addWidget(netherBtn);

        DimensionIconButton endBtn = new DimensionIconButton(
                ctx.x() + (dimBtnSize + gap) * 2, rowY, dimBtnSize, dimBtnSize,
                new ItemStack(Items.END_STONE), Component.literal("End"), END_ICON,
                () -> onSelectDimension.accept(ZoomDimension.END)
        );
        endBtn.setSelected(selectedDimension == ZoomDimension.END);
        ctx.addWidget(endBtn);

        boolean linked = GtaLikeTeleportConfig.areZoomHeightsLinked(selectedDimension);
        double[] outHeights = GtaLikeTeleportConfig.getZoomOutStageHeights(selectedDimension);
        double[] inHeights = GtaLikeTeleportConfig.getZoomInStageHeights(selectedDimension);
        boolean smoothOut = GtaLikeTeleportConfig.isSmoothZoomOutEnabled(selectedDimension);
        boolean smoothIn = GtaLikeTeleportConfig.isSmoothZoomInEnabled(selectedDimension);

        int linkWidth = 86;
        LinkLockButton linkBtn = new LinkLockButton(
                ctx.x() + ctx.width() - linkWidth, rowY + 2, linkWidth, 20,
                () -> {
                    boolean nextLinked = !linked;
                    double[] nextIn = nextLinked ? outHeights : GtaLikeTeleportConfig.getRawZoomInStageHeights(selectedDimension);
                    GtaLikeTeleportConfig.setZoomStageHeights(selectedDimension, nextLinked, outHeights, nextIn);
                    if (nextLinked && smoothOut != smoothIn) {
                        GtaLikeTeleportConfig.setSmoothZoomInEnabled(selectedDimension, smoothOut);
                    }
                    ctx.rebuild();
                }
        );
        linkBtn.setLocked(linked);
        linkBtn.setTooltip(Tooltip.create(Component.translatable(
                linked ? "gtalike_teleport.config.linked.tooltip" : "gtalike_teleport.config.unlinked.tooltip"
        )));
        ctx.addWidget(linkBtn);
        ctx.space(32);

        // Smooth zoom-out toggle
        ctx.addToggleRow(
                Component.translatable(smoothOut ? "gtalike_teleport.option.smooth_zoom_out_on" : "gtalike_teleport.option.smooth_zoom_out_off"),
                Component.translatable("gtalike_teleport.tooltip.smooth_zoom_out"),
                smoothOut,
                enabled -> {
                    GtaLikeTeleportConfig.setSmoothZoomOutEnabled(selectedDimension, enabled);
                    if (linked) {
                        GtaLikeTeleportConfig.setSmoothZoomInEnabled(selectedDimension, enabled);
                    }
                }
        );

        // Zoom-out height slider
        if (smoothOut) {
            SingleValueSlider slider = new SingleValueSlider(
                    ctx.x(), ctx.y(), ctx.width(),
                    Component.translatable(linked ? "gtalike_teleport.config.zoom_heights" : "gtalike_teleport.config.zoom_out_heights"),
                    outHeights[2],
                    GtaLikeTeleportConfig.getMinStageHeight(),
                    GtaLikeTeleportConfig.getMaxStageHeight(),
                    1.0D,
                    false,
                    "m",
                    value -> {
                        double[] updated = new double[]{outHeights[0], outHeights[1], value};
                        GtaLikeTeleportConfig.setZoomStageHeights(selectedDimension, linked, updated, linked ? updated : inHeights);
                    }
            );
            ctx.addWidget(slider);
        } else {
            StageHeightSlider slider = new StageHeightSlider(
                    ctx.x(), ctx.y(), ctx.width(),
                    Component.translatable(linked ? "gtalike_teleport.config.zoom_heights" : "gtalike_teleport.config.zoom_out_heights"),
                    outHeights,
                    updated -> GtaLikeTeleportConfig.setZoomStageHeights(selectedDimension, linked, updated, linked ? updated : inHeights)
            );
            ctx.addWidget(slider);
        }
        ctx.space(StageHeightSlider.HEIGHT + 8);

        if (!linked) {
            ctx.addToggleRow(
                    Component.translatable(smoothIn ? "gtalike_teleport.option.smooth_zoom_in_on" : "gtalike_teleport.option.smooth_zoom_in_off"),
                    Component.translatable("gtalike_teleport.tooltip.smooth_zoom_in"),
                    smoothIn,
                    enabled -> GtaLikeTeleportConfig.setSmoothZoomInEnabled(selectedDimension, enabled)
            );

            if (smoothIn) {
                SingleValueSlider inSlider = new SingleValueSlider(
                        ctx.x(), ctx.y(), ctx.width(),
                        Component.translatable("gtalike_teleport.config.zoom_in_heights"),
                        inHeights[2],
                        GtaLikeTeleportConfig.getMinStageHeight(),
                        GtaLikeTeleportConfig.getMaxStageHeight(),
                        1.0D,
                        false,
                        "m",
                        value -> {
                            double[] updated = new double[]{inHeights[0], inHeights[1], value};
                            GtaLikeTeleportConfig.setZoomStageHeights(selectedDimension, false, outHeights, updated);
                        }
                );
                ctx.addWidget(inSlider);
            } else {
                StageHeightSlider inSlider = new StageHeightSlider(
                        ctx.x(), ctx.y(), ctx.width(),
                        Component.translatable("gtalike_teleport.config.zoom_in_heights"),
                        inHeights,
                        updated -> GtaLikeTeleportConfig.setZoomStageHeights(selectedDimension, false, outHeights, updated)
                );
                ctx.addWidget(inSlider);
            }
            ctx.space(StageHeightSlider.HEIGHT + 6);
        }
    }

    public static void reset(ZoomDimension dimension) {
        double[] defaults = GtaLikeTeleportConfig.getDefaultStageHeights();
        GtaLikeTeleportConfig.setZoomStageHeights(dimension, true, defaults, defaults);
        GtaLikeTeleportConfig.setSmoothZoomOutEnabled(dimension, false);
        GtaLikeTeleportConfig.setSmoothZoomInEnabled(dimension, false);
    }
}
