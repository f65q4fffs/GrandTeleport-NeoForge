package dev.codex.gtaliketeleport.mixin;

import dev.codex.gtaliketeleport.GtaLikeTeleportConfig;
import dev.codex.gtaliketeleport.TeleportTransitionController;
import net.minecraft.client.Camera;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {
    @Inject(method = "setup", at = @At("TAIL"))
    private void gtalikeTeleport$overrideCamera(BlockGetter level, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickProgress, CallbackInfo ci) {
        TeleportTransitionController.CameraFrame frame = TeleportTransitionController.getCameraFrame(tickProgress);
        if (frame == null) {
            return;
        }

        Vec3 cameraPos = clampBelowCaveCeiling(level, focusedEntity, frame.pos());
        CameraAccessor accessor = (CameraAccessor) this;
        accessor.gtalikeTeleport$setPosition(cameraPos);
        accessor.gtalikeTeleport$setRotation(frame.yaw(), frame.pitch());
        TeleportTransitionController.requestTerrainVisibilityUpdate(cameraPos);
    }

    private static Vec3 clampBelowCaveCeiling(BlockGetter level, Entity focusedEntity, Vec3 desiredPos) {
        if (!GtaLikeTeleportConfig.isAntiXrayCaveClampEnabled() || level == null || focusedEntity == null) {
            return desiredPos;
        }
        double startY = focusedEntity.getEyeY();
        if (desiredPos.y <= startY + 0.5D) {
            return desiredPos;
        }
        int blockX = Mth.floor(desiredPos.x);
        int blockZ = Mth.floor(desiredPos.z);
        int minY = Mth.floor(startY + 0.5D);
        int maxY = Mth.floor(desiredPos.y);
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int y = minY; y <= maxY; y++) {
            cursor.set(blockX, y, blockZ);
            if (level.getBlockState(cursor).isSolidRender(level, cursor)) {
                double clampedY = Math.max(startY + 0.1D, y - 0.35D);
                return new Vec3(desiredPos.x, Math.min(desiredPos.y, clampedY), desiredPos.z);
            }
        }
        return desiredPos;
    }
}
