package net.hhdsj.changed_creatures.client.renderer.animate.wing;

import net.ltxprogrammer.changed.client.renderer.animate.HumanoidAnimator;
import net.ltxprogrammer.changed.client.renderer.model.AdvancedHumanoidModel;
import net.ltxprogrammer.changed.entity.ChangedEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class ArmWingCreativeFlyAnimator<T extends ChangedEntity, M extends AdvancedHumanoidModel<T>> extends AbstractProtogenArmWingAnimator<T, M> {
    public ArmWingCreativeFlyAnimator(ModelPart leftWing, ModelPart leftPart0, ModelPart leftPart, ModelPart leftPart1,
                                      ModelPart rightWing, ModelPart rightPart0, ModelPart rightPart, ModelPart rightPart1) {
        super(leftWing, leftPart0, leftPart, leftPart1, rightWing, rightPart0, rightPart, rightPart1);
    }

    public HumanoidAnimator.AnimateStage preferredStage() {
        return HumanoidAnimator.AnimateStage.CREATIVE_FLY;
    }

    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float fly = this.core.flyAmount;

        this.leftWing.xRot  = Mth.lerp(fly, this.leftWing.xRot,  0.0F);
        this.leftWing.yRot  = Mth.lerp(fly, this.leftWing.yRot,  0.0F);
        this.leftWing.zRot  = Mth.lerp(fly, this.leftWing.zRot,  0.0F);
        this.leftPart0.xRot = Mth.lerp(fly, this.leftPart0.xRot, 0.0F);
        this.leftPart0.yRot = Mth.lerp(fly, this.leftPart0.yRot, 0.0F);
        this.leftPart0.zRot = Mth.lerp(fly, this.leftPart0.zRot, 0.0F);
        this.leftPart.xRot  = Mth.lerp(fly, this.leftPart.xRot,  0.0F);
        this.leftPart.yRot  = Mth.lerp(fly, this.leftPart.yRot,  0.0F);
        this.leftPart.zRot  = Mth.lerp(fly, this.leftPart.zRot,  0.0F);
        this.leftPart1.xRot = Mth.lerp(fly, this.leftPart1.xRot, 0.0F);
        this.leftPart1.yRot = Mth.lerp(fly, this.leftPart1.yRot, 0.0F);
        this.leftPart1.zRot = Mth.lerp(fly, this.leftPart1.zRot, 0.0F);

        this.rightWing.xRot  = Mth.lerp(fly, this.rightWing.xRot,  0.0F);
        this.rightWing.yRot  = Mth.lerp(fly, this.rightWing.yRot,  0.0F);
        this.rightWing.zRot  = Mth.lerp(fly, this.rightWing.zRot,  0.0F);
        this.rightPart0.xRot = Mth.lerp(fly, this.rightPart0.xRot, 0.0F);
        this.rightPart0.yRot = Mth.lerp(fly, this.rightPart0.yRot, 0.0F);
        this.rightPart0.zRot = Mth.lerp(fly, this.rightPart0.zRot, 0.0F);
        this.rightPart.xRot  = Mth.lerp(fly, this.rightPart.xRot,  0.0F);
        this.rightPart.yRot  = Mth.lerp(fly, this.rightPart.yRot,  0.0F);
        this.rightPart.zRot  = Mth.lerp(fly, this.rightPart.zRot,  0.0F);
        this.rightPart1.xRot = Mth.lerp(fly, this.rightPart1.xRot, 0.0F);
        this.rightPart1.yRot = Mth.lerp(fly, this.rightPart1.yRot, 0.0F);
        this.rightPart1.zRot = Mth.lerp(fly, this.rightPart1.zRot, 0.0F);
    }
}