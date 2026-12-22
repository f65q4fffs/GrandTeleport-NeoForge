package dev.codex.gtaliketeleport.config;

import dev.codex.gtaliketeleport.GtaLikeTeleportConfig;
import dev.codex.gtaliketeleport.widget.SingleValueSlider;
import net.minecraft.network.chat.Component;

public final class AudioConfigPage {
    private AudioConfigPage() {
    }

    public static void build(ConfigPageContext ctx) {
        ctx.addSectionHeader(
                Component.translatable("gtalike_teleport.config.sounds.title"),
                Component.translatable("gtalike_teleport.config.sounds.desc")
        );

        String pack = GtaLikeTeleportConfig.getSoundPack();
        Component packLabel = switch (pack) {
            case GtaLikeTeleportConfig.SOUND_PACK_DEFAULT -> Component.translatable("gtalike_teleport.option.sound_mode.default");
            case GtaLikeTeleportConfig.SOUND_PACK_OFF -> Component.translatable("gtalike_teleport.option.sound_mode.off");
            default -> Component.translatable("gtalike_teleport.option.sound_mode.gta");
        };

        ctx.addActionRow(
                Component.translatable("gtalike_teleport.option.sound_pack", packLabel),
                packLabel,
                Component.translatable("gtalike_teleport.tooltip.sound_pack"),
                () -> {
                    String next = switch (pack) {
                        case GtaLikeTeleportConfig.SOUND_PACK_GTA -> GtaLikeTeleportConfig.SOUND_PACK_DEFAULT;
                        case GtaLikeTeleportConfig.SOUND_PACK_DEFAULT -> GtaLikeTeleportConfig.SOUND_PACK_OFF;
                        default -> GtaLikeTeleportConfig.SOUND_PACK_GTA;
                    };
                    GtaLikeTeleportConfig.setSoundPack(next);
                    ctx.rebuild();
                }
        );

        ctx.space(6);
        SingleValueSlider volumeSlider = new SingleValueSlider(
                ctx.x(), ctx.y(), ctx.width(),
                Component.translatable("gtalike_teleport.option.sound_volume_mod_gta"),
                GtaLikeTeleportConfig.getCustomSoundVolume(),
                GtaLikeTeleportConfig.getMinSoundVolume(),
                GtaLikeTeleportConfig.getMaxSoundVolume(),
                0.1D,
                false,
                "",
                GtaLikeTeleportConfig::setCustomSoundVolume
        );
        volumeSlider.active = GtaLikeTeleportConfig.isTeleportSoundsEnabled();
        ctx.addWidget(volumeSlider);
        ctx.space(SingleValueSlider.HEIGHT + 6);
    }

    public static void reset() {
        GtaLikeTeleportConfig.setSoundPack(GtaLikeTeleportConfig.SOUND_PACK_GTA);
        GtaLikeTeleportConfig.setCustomSoundVolume(GtaLikeTeleportConfig.getDefaultCustomSoundVolume());
    }
}
