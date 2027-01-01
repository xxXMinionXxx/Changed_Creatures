package net.hhdsj.changed_creatures.mixin.changed;

import com.llamalad7.mixinextras.sugar.Local;
import net.hhdsj.changed_creatures.DEBUG;
import net.hhdsj.changed_creatures.init.ChangedCreatureModTransfurVariants;
import net.ltxprogrammer.changed.client.renderer.TransfurredPlayerRenderer;
import net.ltxprogrammer.changed.process.ProcessTransfur;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@OnlyIn(Dist.CLIENT)
@Mixin(TransfurredPlayerRenderer.class)
public class TransfurredPlayerRendererMixin {
    @ModifyArg(
            method = "renderHand*",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/ltxprogrammer/changed/client/FormRenderHandler;renderHand(Lnet/minecraft/client/renderer/entity/EntityRenderer;Lnet/ltxprogrammer/changed/entity/ChangedEntity;Lnet/minecraft/world/entity/HumanoidArm;Lnet/minecraft/client/model/geom/PartPose;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IFZ)V"
            ),
            index = 3
    )
    private PartPose cc$renderHand(
            PartPose original,
            @Local(argsOnly = true) HumanoidArm hand,
            @Local(argsOnly = true) AbstractClientPlayer player
    ) {
        if (player != Minecraft.getInstance().player) return original;

        var variantOptional = ProcessTransfur.getPlayerTransfurVariantSafe(player);
        if (variantOptional.isEmpty()) return original;
        if (variantOptional.get().getParent() != ChangedCreatureModTransfurVariants.EMBER_PROTOGEN_DRAGON.get()) return original;

        float yawOffset;
        float pitchOffset;
        float rollOffset;

        if (hand == HumanoidArm.RIGHT) {
            yawOffset = DEBUG.wingY;
            pitchOffset = DEBUG.wingX;
            rollOffset = DEBUG.wingZ;
        } else {
            yawOffset = DEBUG.wingY;
            pitchOffset = DEBUG.wingX;
            rollOffset = DEBUG.wingZ;
        }

        return PartPose.offsetAndRotation(
                original.x,
                original.y,
                original.z,
                original.xRot + pitchOffset,
                original.yRot + yawOffset,
                original.zRot + rollOffset
        );
    }
}

