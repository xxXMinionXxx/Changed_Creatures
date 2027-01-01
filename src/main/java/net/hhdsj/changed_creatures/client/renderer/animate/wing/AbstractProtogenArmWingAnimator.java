package net.hhdsj.changed_creatures.client.renderer.animate.wing;

import net.ltxprogrammer.changed.client.renderer.animate.HumanoidAnimator;
import net.ltxprogrammer.changed.client.renderer.model.AdvancedHumanoidModel;
import net.ltxprogrammer.changed.entity.ChangedEntity;
import net.minecraft.client.model.geom.ModelPart;

public abstract class AbstractProtogenArmWingAnimator<T extends ChangedEntity, M extends AdvancedHumanoidModel<T>> extends HumanoidAnimator.Animator<T, M> {

    public final ModelPart leftWing;
    public final ModelPart leftPart0;
    public final ModelPart leftPart;
    public final ModelPart leftPart1;
    public final ModelPart rightWing;
    public final ModelPart rightPart0;
    public final ModelPart rightPart;
    public final ModelPart rightPart1;

    protected AbstractProtogenArmWingAnimator(ModelPart leftWing, ModelPart leftPart0, ModelPart leftPart, ModelPart leftPart1,
                                              ModelPart rightWing, ModelPart rightPart0, ModelPart rightPart, ModelPart rightPart1) {
        this.leftWing = leftWing;
        this.leftPart0 = leftPart0;
        this.leftPart = leftPart;
        this.leftPart1 = leftPart1;
        this.rightWing = rightWing;
        this.rightPart0 = rightPart0;
        this.rightPart = rightPart;
        this.rightPart1 = rightPart1;
    }
}