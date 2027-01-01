package net.hhdsj.changed_creatures.client.models.protogen;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hhdsj.changed_creatures.ChangedCreature;
import net.hhdsj.changed_creatures.client.renderer.animate.ChangedCreaturesAnimatorPresets;
import net.hhdsj.changed_creatures.entity.protogen.EmberProtogenEntity;
import net.ltxprogrammer.changed.client.renderer.animate.HumanoidAnimator;
import net.ltxprogrammer.changed.client.renderer.model.AdvancedHumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.HumanoidArm;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ModelEmberProtogen extends AdvancedHumanoidModel<EmberProtogenEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            ChangedCreature.ChangedCreatureModelResourceLocation("ember_protogen_dragon");
    public final ModelPart RightLeg;
    public final ModelPart LeftLeg;
    public final ModelPart Head;
    public final ModelPart Torso;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart Tail;
    public final HumanoidAnimator<EmberProtogenEntity, ModelEmberProtogen> animator;

    public ModelEmberProtogen(ModelPart root) {
        super(root);
        this.RightLeg = root.getChild("RightLeg");
        this.LeftLeg = root.getChild("LeftLeg");
        this.Head = root.getChild("Head");
        this.Torso = root.getChild("Torso");
        this.RightArm = root.getChild("RightArm");
        this.LeftArm = root.getChild("LeftArm");
        this.Tail = this.Torso.getChild("Tail");

        var tailPrimary = Tail.getChild("TailPrimary");
        var tailSecondary = tailPrimary.getChild("TailSecondary");
        var tailTertiary = tailSecondary.getChild("TailTertiary");

        var leftLowerLeg = LeftLeg.getChild("LeftLowerLeg");
        var leftFoot = leftLowerLeg.getChild("LeftFoot");
        var rightLowerLeg = RightLeg.getChild("RightLowerLeg");
        var rightFoot = rightLowerLeg.getChild("RightFoot");

        var RightWing = RightArm.getChild("RightWing");
        var RightPart0 = RightWing.getChild("RightPart0");
        var RightPart = RightPart0.getChild("RightPart");
        var RightPart1 = RightPart.getChild("RightPart1");
        var LeftWing = LeftArm.getChild("LeftWing");
        var LeftPart0 = LeftWing.getChild("LeftPart0");
        var LeftPart = LeftPart0.getChild("LeftPart");
        var LeftPart1 = LeftPart.getChild("LeftPart1");
        this.animator = HumanoidAnimator.of(this).hipOffset(-1.5f)
                .addPreset(ChangedCreaturesAnimatorPresets.protogenArmWingLike(
                        Head,
                        Torso, LeftArm, RightArm, Tail, List.of(tailPrimary),
                        LeftLeg, leftLowerLeg, leftFoot, leftFoot.getChild("LeftPad"),
                        RightLeg, rightLowerLeg, rightFoot, rightFoot.getChild("RightPad"),
                        LeftWing, LeftPart0,LeftPart,LeftPart1, RightWing, RightPart0,RightPart,RightPart1));
    }

    @SuppressWarnings("unused")
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(24, 23).addBox(-3.0F, -6.0F, -2.0F, 6.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(76, 42).addBox(-3.0F, -6.0F, -3.6F, 6.0F, 6.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offset(0.0F, -1.0F, 0.0F));

        PartDefinition Mark = Head.addOrReplaceChild("Mark", CubeListBuilder.create().texOffs(0, 35).addBox(-2.0F, -2.5F, -6.7667F, 4.0F, 5.0F, 6.0F, new CubeDeformation(0.02F)), PartPose.offsetAndRotation(0.0F, -3.0F, -2.9333F, 0.0175F, 0.0F, 0.0F));

        PartDefinition cube_r1 = Mark.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(16, 52).addBox(0.0F, -3.0F, -8.0F, 1.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.725F, 0.5F, 1.3083F, 0.0F, 0.0873F, 0.0F));

        PartDefinition cube_r2 = Mark.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(46, 22).addBox(-1.0F, -3.0F, -8.0F, 1.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.725F, 0.5F, 1.3083F, 0.0F, -0.0873F, 0.0F));

        PartDefinition bone = Head.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(-2.9F, -2.1F, -1.4F));

        PartDefinition cube_r3 = bone.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(92, 42).addBox(-0.5F, -2.0F, -2.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F))
                .texOffs(90, 0).addBox(4.3F, -2.0F, -2.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r4 = bone.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(54, 0).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F))
                .texOffs(54, 4).addBox(5.7F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2F, -0.1F, 0.2F, 0.7854F, 0.0F, 0.0F));

        PartDefinition hair = Head.addOrReplaceChild("hair", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -2.9F, -4.3F, 7.0F, 14.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.5F, 2.5F));

        PartDefinition LeftEar = Head.addOrReplaceChild("LeftEar", CubeListBuilder.create(), PartPose.offset(0.0F, 0.5F, 2.0F));

        PartDefinition RightEar = Head.addOrReplaceChild("RightEar", CubeListBuilder.create(), PartPose.offset(0.0F, 0.5F, 2.0F));

        PartDefinition LeftHorns = Head.addOrReplaceChild("LeftHorns", CubeListBuilder.create(), PartPose.offset(1.3F, -5.0F, -2.7F));

        PartDefinition Horn_r1 = LeftHorns.addOrReplaceChild("Horn_r1", CubeListBuilder.create().texOffs(94, 69).addBox(-0.5F, -2.8434F, -1.0373F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.151F, -0.8141F, 0.5922F, -0.8639F, 0.1745F, 0.0F));

        PartDefinition RightHorns = Head.addOrReplaceChild("RightHorns", CubeListBuilder.create(), PartPose.offset(-1.3F, -5.0F, -2.7F));

        PartDefinition Horn_r2 = RightHorns.addOrReplaceChild("Horn_r2", CubeListBuilder.create().texOffs(94, 75).addBox(-0.5F, -2.8434F, -1.0373F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.151F, -0.8141F, 0.5922F, -0.8639F, -0.1745F, 0.0F));

        PartDefinition LeftEar2 = Head.addOrReplaceChild("LeftEar2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.5F, 2.0F));

        PartDefinition cube_r5 = LeftEar2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(86, 21).addBox(-1.0F, -5.0F, -2.0F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8F, -4.1F, -2.1F, -0.4501F, -0.016F, 0.4293F));

        PartDefinition cube_r6 = LeftEar2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(48, 34).addBox(-1.0F, -5.0F, -2.0F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8F, -3.2F, -1.8F, -0.8531F, 0.4303F, 0.7905F));

        PartDefinition RightEar2 = Head.addOrReplaceChild("RightEar2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.5F, 2.0F));

        PartDefinition cube_r7 = RightEar2.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(58, 86).addBox(-1.0F, -5.0F, -2.0F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8F, -4.1F, -2.1F, -0.4501F, 0.016F, -0.4293F));

        PartDefinition cube_r8 = RightEar2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(80, 82).addBox(-1.0F, -5.0F, -2.0F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8F, -3.2F, -1.8F, -0.8531F, -0.4303F, -0.7905F));

        PartDefinition Torso = partdefinition.addOrReplaceChild("Torso", CubeListBuilder.create().texOffs(0, 19).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 112).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.05F))
                .texOffs(24, 34).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.09F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition fur_r1 = Torso.addOrReplaceChild("fur_r1", CubeListBuilder.create().texOffs(24, 0).addBox(-5.0F, -2.5F, -3.0F, 9.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.9F, -0.2F, 0.1047F, 0.0F, 0.0F));

        PartDefinition Tail = Torso.addOrReplaceChild("Tail", CubeListBuilder.create(), PartPose.offset(0.0F, 10.0F, 0.0F));

        PartDefinition TailPrimary = Tail.addOrReplaceChild("TailPrimary", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1309F, 0.0F, 0.0F));

        PartDefinition Base_r1 = TailPrimary.addOrReplaceChild("Base_r1", CubeListBuilder.create().texOffs(104, 109).addBox(-2.0F, 0.75F, -1.4F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.0908F, 0.0F, 0.0F));

        PartDefinition TailSecondary = TailPrimary.addOrReplaceChild("TailSecondary", CubeListBuilder.create(), PartPose.offset(0.0F, 1.25F, 4.5F));

        PartDefinition Base_r2 = TailSecondary.addOrReplaceChild("Base_r2", CubeListBuilder.create().texOffs(104, 86).addBox(-2.0F, -0.25F, -1.9F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 1.3526F, 0.0F, 0.0F));

        PartDefinition TailTertiary = TailSecondary.addOrReplaceChild("TailTertiary", CubeListBuilder.create(), PartPose.offset(0.0F, 0.75F, 4.5F));

        PartDefinition Base_r3 = TailTertiary.addOrReplaceChild("Base_r3", CubeListBuilder.create().texOffs(106, 38).addBox(-2.0F, 5.05F, -2.8F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.15F)), PartPose.offsetAndRotation(0.0F, -0.25F, -4.5F, 1.5184F, 0.0F, 0.0F));

        PartDefinition TailQuaternary = TailTertiary.addOrReplaceChild("TailQuaternary", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, 7.5F));

        PartDefinition Base_r4 = TailQuaternary.addOrReplaceChild("Base_r4", CubeListBuilder.create().texOffs(105, 62).addBox(-2.0F, 4.6F, -3.6F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(0.0F, -1.0F, -5.5F, 1.6581F, 0.0F, 0.0F));

        PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(76, 34).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(76, 58).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(-5.0F, 2.0F, 0.0F));

        PartDefinition cube_r9 = RightArm.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(40, 65).mirror().addBox(-1.0F, -6.0F, 0.0F, 0.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0F, 5.0F, 1.1F, 0.0F, -0.4189F, 0.0F));

        PartDefinition cube_r10 = RightArm.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(86, 29).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition RightWing = RightArm.addOrReplaceChild("RightWing", CubeListBuilder.create().texOffs(12, 89).addBox(-3.2F, 1.4F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(78, 21).addBox(-3.0F, 2.0F, -1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 0.1F, 0.0F));

        PartDefinition cube_r11 = RightWing.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(30, 65).addBox(-1.0F, -6.0F, 0.0F, 0.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 5.0F, 0.3F, 0.0F, -0.4189F, 0.0F));

        PartDefinition RightPart0 = RightWing.addOrReplaceChild("RightPart0", CubeListBuilder.create(), PartPose.offset(-2.0F, 13.0F, 0.0F));

        PartDefinition cube_r12 = RightPart0.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(32, 52).addBox(-4.2679F, -0.134F, 0.5F, 7.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, -1.0F, -0.1F, 0.0F, 0.0F, 1.7453F));

        PartDefinition cube_r13 = RightPart0.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(20, 42).addBox(-4.2679F, 0.866F, 0.5F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, -9.1F, -0.0994F, 0.0F, 0.0F, 1.0472F));

        PartDefinition cube_r14 = RightPart0.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(84, 90).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.8F, -1.1F, 0.0F, 0.0F, 0.0F, 2.138F));

        PartDefinition RightPart = RightPart0.addOrReplaceChild("RightPart", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r15 = RightPart.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(44, 9).addBox(-7.2679F, -0.134F, 0.5F, 8.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 10.8F, -0.0996F, 0.0F, 0.0F, 1.3526F));

        PartDefinition cube_r16 = RightPart.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(68, 86).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-0.2F, -0.1F, 0.0F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r17 = RightPart.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(0, 59).addBox(2.7321F, -0.134F, 0.5F, 7.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, -1.0F, -0.0999F, 0.0F, 0.0F, 1.7453F));

        PartDefinition cube_r18 = RightPart.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(30, 81).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.7F, -0.1F, 0.0F, 0.0F, 0.0F, 1.1083F));

        PartDefinition RightPart1 = RightPart.addOrReplaceChild("RightPart1", CubeListBuilder.create(), PartPose.offset(-2.0F, 13.0F, 0.0F));

        PartDefinition cube_r19 = RightPart1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(60, 67).addBox(0.7321F, 2.866F, 0.5F, 8.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7F, -2.2F, -0.0992F, 0.0F, 0.0F, 1.3526F));

        PartDefinition cube_r20 = RightPart1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(80, 90).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.3F, -0.6F, 0.0F, 0.0F, 0.0F, 0.7156F));

        PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(76, 50).addBox(-1.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(76, 66).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.05F)), PartPose.offset(5.0F, 2.0F, 0.0F));

        PartDefinition cube_r21 = LeftArm.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(40, 65).addBox(1.0F, -6.0F, 0.0F, 0.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 5.0F, 1.1F, 0.0F, 0.4189F, 0.0F));

        PartDefinition cube_r22 = LeftArm.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(94, 12).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition LeftWing = LeftArm.addOrReplaceChild("LeftWing", CubeListBuilder.create().texOffs(0, 90).addBox(0.2F, 1.4F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(34, 81).addBox(1.0F, 2.0F, -1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, 0.1F, 0.0F));

        PartDefinition cube_r23 = LeftWing.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(50, 65).addBox(1.0F, -6.0F, 0.0F, 0.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 5.0F, 0.3F, 0.0F, 0.4189F, 0.0F));

        PartDefinition LeftPart0 = LeftWing.addOrReplaceChild("LeftPart0", CubeListBuilder.create(), PartPose.offset(2.0F, 13.0F, 0.0F));

        PartDefinition cube_r24 = LeftPart0.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(46, 52).addBox(-2.7321F, -0.134F, 0.5F, 7.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, -1.0F, -0.1F, 0.0F, 0.0F, -1.7453F));

        PartDefinition cube_r25 = LeftPart0.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(40, 42).addBox(-5.7321F, 0.866F, 0.5F, 10.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2F, -9.1F, -0.0994F, 0.0F, 0.0F, -1.0472F));

        PartDefinition cube_r26 = LeftPart0.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(92, 29).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.8F, -1.1F, 0.0F, 0.0F, 0.0F, -2.138F));

        PartDefinition LeftPart = LeftPart0.addOrReplaceChild("LeftPart", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r27 = LeftPart.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(0, 46).addBox(-0.7321F, -0.134F, 0.5F, 8.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7F, 10.8F, -0.0996F, 0.0F, 0.0F, -1.3526F));

        PartDefinition cube_r28 = LeftPart.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(24, 89).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.2F, -0.1F, 0.0F, 0.0F, 0.0F, -0.1745F));

        PartDefinition cube_r29 = LeftPart.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(60, 0).addBox(-9.7321F, -0.134F, 0.5F, 7.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, -1.0F, -0.0999F, 0.0F, 0.0F, -1.7453F));

        PartDefinition cube_r30 = LeftPart.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(42, 81).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 16.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.7F, -0.1F, 0.0F, 0.0F, 0.0F, -1.1083F));

        PartDefinition LeftPart1 = LeftPart.addOrReplaceChild("LeftPart1", CubeListBuilder.create(), PartPose.offset(2.0F, 13.0F, 0.0F));

        PartDefinition cube_r31 = LeftPart1.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(0, 74).addBox(-8.732F, 2.866F, 0.5F, 8.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7F, -2.2F, -0.0992F, 0.0F, 0.0F, -1.3526F));

        PartDefinition cube_r32 = LeftPart1.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(90, 82).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.3F, -0.6F, 0.0F, 0.0F, 0.0F, -0.7156F));

        PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create(), PartPose.offset(2.5F, 10.5F, 0.0F));

        PartDefinition LeftThigh_r1 = LeftLeg.addOrReplaceChild("LeftThigh_r1", CubeListBuilder.create().texOffs(62, 13).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(60, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.02F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2182F, 0.0F, 0.0F));

        PartDefinition LeftLowerLeg = LeftLeg.addOrReplaceChild("LeftLowerLeg", CubeListBuilder.create(), PartPose.offset(0.0F, 6.375F, -3.45F));

        PartDefinition LeftCalf_r1 = LeftLowerLeg.addOrReplaceChild("LeftCalf_r1", CubeListBuilder.create().texOffs(62, 24).addBox(-2.01F, -0.125F, -2.9F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.125F, 1.95F, 0.8727F, 0.0F, 0.0F));

        PartDefinition LeftFoot = LeftLowerLeg.addOrReplaceChild("LeftFoot", CubeListBuilder.create(), PartPose.offset(0.0F, 0.8F, 7.175F));

        PartDefinition LeftArch_r1 = LeftFoot.addOrReplaceChild("LeftArch_r1", CubeListBuilder.create().texOffs(16, 74).addBox(-2.0F, -8.45F, -0.725F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 7.075F, -4.975F, -0.3491F, 0.0F, 0.0F));

        PartDefinition LeftPad = LeftFoot.addOrReplaceChild("LeftPad", CubeListBuilder.create().texOffs(78, 9).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.325F, -4.425F));

        PartDefinition Left = LeftPad.addOrReplaceChild("Left", CubeListBuilder.create(), PartPose.offset(2.0F, 4.6F, 1.375F));

        PartDefinition r1 = Left.addOrReplaceChild("r1", CubeListBuilder.create().texOffs(94, 16).addBox(-0.5F, -0.2248F, -2.0908F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.55F, -3.3002F, -1.5092F, 0.0F, -0.3054F, 0.0F));

        PartDefinition righttoe_r1 = r1.addOrReplaceChild("righttoe_r1", CubeListBuilder.create().texOffs(20, 39).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0752F, -1.2658F, -0.7941F, 0.0F, 0.0F));

        PartDefinition r2 = Left.addOrReplaceChild("r2", CubeListBuilder.create().texOffs(34, 94).addBox(-0.5F, -0.2248F, -2.0908F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-1.525F, -3.3002F, -1.8092F, 0.0F, -0.0436F, 0.0F));

        PartDefinition righttoe_r2 = r2.addOrReplaceChild("righttoe_r2", CubeListBuilder.create().texOffs(16, 46).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0752F, -1.2658F, -0.7941F, 0.0F, 0.0F));

        PartDefinition r3 = Left.addOrReplaceChild("r3", CubeListBuilder.create().texOffs(58, 94).addBox(-0.5F, -0.2248F, -2.0908F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-2.525F, -3.3002F, -1.8092F, 0.0F, 0.048F, 0.0F));

        PartDefinition righttoe_r3 = r3.addOrReplaceChild("righttoe_r3", CubeListBuilder.create().texOffs(16, 49).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0752F, -1.2658F, -0.7941F, 0.0F, 0.0F));

        PartDefinition r4 = Left.addOrReplaceChild("r4", CubeListBuilder.create().texOffs(94, 80).addBox(-0.5F, -0.2248F, -1.9908F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-3.525F, -3.3002F, -1.6092F, 0.0F, 0.2182F, 0.0F));

        PartDefinition righttoe_r4 = r4.addOrReplaceChild("righttoe_r4", CubeListBuilder.create().texOffs(74, 9).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0752F, -1.1658F, -0.7941F, 0.0F, 0.0F));

        PartDefinition LeftPad2 = LeftPad.addOrReplaceChild("LeftPad2", CubeListBuilder.create().texOffs(0, 72).addBox(-1.0F, 1.125F, -2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.08F))
                .texOffs(90, 6).addBox(-1.0F, 1.05F, -0.6F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(4, 72).addBox(-2.0F, 1.125F, -1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.08F))
                .texOffs(8, 72).addBox(0.0F, 1.125F, -2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.08F))
                .texOffs(12, 87).addBox(1.0F, 1.125F, -1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.08F)), PartPose.offset(0.0F, 0.0F, 0.8F));

        PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create(), PartPose.offset(-2.5F, 10.5F, 0.0F));

        PartDefinition RightThigh_r1 = RightLeg.addOrReplaceChild("RightThigh_r1", CubeListBuilder.create().texOffs(60, 56).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.02F))
                .texOffs(60, 45).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2182F, 0.0F, 0.0F));

        PartDefinition RightLowerLeg = RightLeg.addOrReplaceChild("RightLowerLeg", CubeListBuilder.create(), PartPose.offset(0.0F, 6.375F, -3.45F));

        PartDefinition RightCalf_r1 = RightLowerLeg.addOrReplaceChild("RightCalf_r1", CubeListBuilder.create().texOffs(14, 64).addBox(-1.99F, -0.125F, -2.9F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.125F, 1.95F, 0.8727F, 0.0F, 0.0F));

        PartDefinition RightFoot = RightLowerLeg.addOrReplaceChild("RightFoot", CubeListBuilder.create(), PartPose.offset(0.0F, 0.8F, 7.175F));

        PartDefinition RightArch_r1 = RightFoot.addOrReplaceChild("RightArch_r1", CubeListBuilder.create().texOffs(60, 77).addBox(-2.0F, -8.45F, -0.725F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 7.075F, -4.975F, -0.3491F, 0.0F, 0.0F));

        PartDefinition RightPad = RightFoot.addOrReplaceChild("RightPad", CubeListBuilder.create().texOffs(78, 15).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.325F, -4.425F));

        PartDefinition RightPad2 = RightPad.addOrReplaceChild("RightPad2", CubeListBuilder.create().texOffs(94, 9).addBox(-1.0F, 1.05F, -0.6F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(94, 19).addBox(-2.0F, 1.125F, -1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.08F))
                .texOffs(20, 95).addBox(1.0F, 1.125F, -1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.08F))
                .texOffs(46, 95).addBox(-1.0F, 1.125F, -2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.08F))
                .texOffs(50, 95).addBox(0.0F, 1.125F, -2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.08F)), PartPose.offset(0.0F, 0.0F, 0.8F));

        PartDefinition Right = RightPad.addOrReplaceChild("Right", CubeListBuilder.create(), PartPose.offset(-2.0F, 4.6F, 1.375F));

        PartDefinition r5 = Right.addOrReplaceChild("r5", CubeListBuilder.create().texOffs(94, 83).addBox(-0.5F, -0.2248F, -2.0908F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.55F, -3.3002F, -1.5092F, 0.0F, 0.3054F, 0.0F));

        PartDefinition lefttoe_r1 = r5.addOrReplaceChild("lefttoe_r1", CubeListBuilder.create().texOffs(12, 84).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0752F, -1.2658F, -0.7941F, 0.0F, 0.0F));

        PartDefinition r6 = Right.addOrReplaceChild("r6", CubeListBuilder.create().texOffs(94, 86).addBox(-0.5F, -0.2248F, -2.0908F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(1.525F, -3.3002F, -1.8092F, 0.0F, 0.0436F, 0.0F));

        PartDefinition lefttoe_r2 = r6.addOrReplaceChild("lefttoe_r2", CubeListBuilder.create().texOffs(64, 94).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0752F, -1.2658F, -0.7941F, 0.0F, 0.0F));

        PartDefinition r7 = Right.addOrReplaceChild("r7", CubeListBuilder.create().texOffs(94, 89).addBox(-0.5F, -0.2248F, -2.0908F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(2.525F, -3.3002F, -1.8092F, 0.0F, -0.048F, 0.0F));

        PartDefinition lefttoe_r3 = r7.addOrReplaceChild("lefttoe_r3", CubeListBuilder.create().texOffs(12, 95).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0752F, -1.2658F, -0.7941F, 0.0F, 0.0F));

        PartDefinition r8 = Right.addOrReplaceChild("r8", CubeListBuilder.create().texOffs(94, 92).addBox(-0.5F, -0.2248F, -1.9908F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(3.525F, -3.3002F, -1.6092F, 0.0F, -0.2182F, 0.0F));

        PartDefinition lefttoe_r4 = r8.addOrReplaceChild("lefttoe_r4", CubeListBuilder.create().texOffs(16, 95).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0752F, -1.1658F, -0.7941F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    public void setupHand(EmberProtogenEntity entity) {
        animator.setupHand();
    }


    public ModelPart getArm(HumanoidArm p_102852_) {
        return p_102852_ == HumanoidArm.LEFT ? this.LeftArm : this.RightArm;
    }

    public ModelPart getLeg(HumanoidArm p_102852_) {
        return p_102852_ == HumanoidArm.LEFT ? this.LeftLeg : this.RightLeg;
    }

    public ModelPart getHead() {
        return this.Head;
    }

    public ModelPart getTorso() {
        return Torso;
    }

    @Override
    public HumanoidAnimator<EmberProtogenEntity, ModelEmberProtogen> getAnimator(EmberProtogenEntity entity) {
        return this.animator;
    }

    public void setupAnim(@NotNull EmberProtogenEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
    /*
	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.LeftLeg.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
		this.RightArm.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * limbSwingAmount;
		this.Head.yRot = netHeadYaw / (180F / (float) Math.PI);
		this.Head.xRot = headPitch / (180F / (float) Math.PI);
		this.RightLeg.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
		this.LeftArm.xRot = Mth.cos(limbSwing * 0.6662F) * limbSwingAmount;
	}
*/

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        Torso.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
