package net.hhdsj.changed_creatures.client.renderer.animate.wing;

import net.ltxprogrammer.changed.client.renderer.animate.HumanoidAnimator;
import net.ltxprogrammer.changed.client.renderer.model.AdvancedHumanoidModel;
import net.ltxprogrammer.changed.entity.ChangedEntity;
import net.minecraft.client.model.geom.ModelPart;
import org.jetbrains.annotations.NotNull;

public class HandWingInitAnimator <T extends ChangedEntity, M extends AdvancedHumanoidModel<T>> extends AbstractProtogenArmWingAnimator<T, M> {
    public HandWingInitAnimator(ModelPart leftWing, ModelPart leftPart0, ModelPart leftPart, ModelPart leftPart1,
                                ModelPart rightWing, ModelPart rightPart0, ModelPart rightPart, ModelPart rightPart1) {
        super(leftWing, leftPart0,leftPart,leftPart1, rightWing, rightPart0,rightPart,rightPart1);
    }

    public HumanoidAnimator.AnimateStage preferredStage() {
        return HumanoidAnimator.AnimateStage.INIT;
    }

    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.leftWing.xRot = 0.0F;
        this.leftWing.yRot = 0.0F;
        this.leftWing.zRot = 0.0F;
        this.leftPart0.xRot = (float)Math.toRadians(90);
        this.leftPart0.yRot = (float)Math.toRadians(-37.5);
        this.leftPart0.zRot = (float)Math.toRadians(-67.5);
        this.leftPart.xRot = (float)Math.toRadians(5);
        this.leftPart.yRot = 0.0F;
        this.leftPart.zRot = (float)Math.toRadians(-35);
        this.leftPart1.xRot = 0.0F;
        this.leftPart1.yRot = 0.0F;
        this.leftPart1.zRot = (float)Math.toRadians(-35);
        this.rightWing.xRot = 0.0F;
        this.rightWing.yRot = 0.0F;
        this.rightWing.zRot = 0.0F;
        this.rightPart0.xRot = (float)Math.toRadians(90);
        this.rightPart0.yRot = (float)Math.toRadians(37.5);
        this.rightPart0.zRot = (float)Math.toRadians(67.5);
        this.rightPart.xRot = (float)Math.toRadians(5);
        this.rightPart.yRot = 0.0F;
        this.rightPart.zRot = (float)Math.toRadians(35);
        this.rightPart1.xRot = 0.0F;
        this.rightPart1.yRot = 0.0F;
        this.rightPart1.zRot = (float)Math.toRadians(35);
    }
}
