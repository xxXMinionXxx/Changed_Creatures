package net.hhdsj.changed_creatures.client.renderer.animate.wing;

import net.ltxprogrammer.changed.client.renderer.animate.HumanoidAnimator;
import net.ltxprogrammer.changed.client.renderer.animate.upperbody.AbstractUpperBodyAnimator;
import net.ltxprogrammer.changed.client.renderer.model.AdvancedHumanoidModel;
import net.ltxprogrammer.changed.entity.ChangedEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import org.jetbrains.annotations.NotNull;

public class ArmWingedUpperBodyCreativeFlyAnimator <T extends ChangedEntity, M extends AdvancedHumanoidModel<T>> extends AbstractUpperBodyAnimator<T, M> {
    public ArmWingedUpperBodyCreativeFlyAnimator(ModelPart head, ModelPart torso, ModelPart leftArm, ModelPart rightArm) {
        super(head, torso, leftArm, rightArm);
    }

    @Override
    public HumanoidAnimator.AnimateStage preferredStage() {
        return HumanoidAnimator.AnimateStage.CREATIVE_FLY;
    }

    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float flapWave = Mth.cos(ageInTicks * 0.2F);
        flapWave *= flapWave;

        float bodyBob = Mth.map(flapWave, 0.0F, 1.0F, -0.5F, 0.5F);

        this.torso.y    = Mth.lerp(this.core.flyAmount, this.torso.y,    bodyBob - 1.0F);
        this.leftArm.y  = Mth.lerp(this.core.flyAmount, this.leftArm.y,  bodyBob + 1.0F);
        this.rightArm.y = Mth.lerp(this.core.flyAmount, this.rightArm.y, bodyBob + 1.0F);

        this.torso.z    += Mth.lerp(this.core.flyAmount, 0.0F, -1.0F);
        this.leftArm.z  += Mth.lerp(this.core.flyAmount, 0.0F,  1.0F);
        this.rightArm.z += Mth.lerp(this.core.flyAmount, 0.0F,  1.0F);

        this.torso.xRot = Mth.lerp(this.core.flyAmount, this.torso.xRot,
                (float) Math.toRadians(45.0F));

        float flapDeg = Mth.map(flapWave, 0.0F, 1.0F, -20.0F, 32.0F);
        float flapRad = (float) Math.toRadians(flapDeg);

        InteractionHand leftInteractionArm  = entity.getMainArm() == HumanoidArm.LEFT
                ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
        InteractionHand rightInteractionArm = entity.getMainArm() == HumanoidArm.RIGHT
                ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
        boolean usingItem     = entity.isUsingItem();
        boolean animateLeft   = !usingItem || entity.getUsedItemHand() != leftInteractionArm;
        boolean animateRight  = !usingItem || entity.getUsedItemHand() != rightInteractionArm;

        if (animateLeft) {
            this.leftArm.xRot = HumanoidAnimator.rotlerpRad(this.core.flyAmount,
                    this.leftArm.xRot, 0.0F);
            this.leftArm.yRot = HumanoidAnimator.rotlerpRad(this.core.flyAmount,
                    this.leftArm.yRot, -90.0F);
            this.leftArm.zRot = HumanoidAnimator.rotlerpRad(this.core.flyAmount,
                    this.leftArm.zRot, -(flapRad + (float) Math.toRadians(80.0F)));
        }

        if (animateRight) {
            this.rightArm.xRot = HumanoidAnimator.rotlerpRad(this.core.flyAmount,
                    this.rightArm.xRot, 0.0F);
            this.rightArm.yRot = HumanoidAnimator.rotlerpRad(this.core.flyAmount,
                    this.rightArm.yRot, 90.0F);
            this.rightArm.zRot = HumanoidAnimator.rotlerpRad(this.core.flyAmount,
                    this.rightArm.zRot, flapRad + (float) Math.toRadians(80.0F));
        }
    }
}