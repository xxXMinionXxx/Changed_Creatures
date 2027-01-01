package net.hhdsj.changed_creatures.client.renderer.protogen;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hhdsj.changed_creatures.ChangedCreature;
import net.hhdsj.changed_creatures.client.models.protogen.ModelEmberProtogen;
import net.hhdsj.changed_creatures.entity.protogen.EmberProtogenEntity;
import net.ltxprogrammer.changed.client.renderer.AdvancedHumanoidRenderer;
import net.ltxprogrammer.changed.client.renderer.layers.EmissiveBodyLayer;
import net.ltxprogrammer.changed.client.renderer.layers.GasMaskLayer;
import net.ltxprogrammer.changed.client.renderer.layers.LatexParticlesLayer;
import net.ltxprogrammer.changed.client.renderer.layers.TransfurCapeLayer;
import net.ltxprogrammer.changed.client.renderer.model.armor.ArmorLatexMaleWolfModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class EmberProtogenDragonRenderer extends AdvancedHumanoidRenderer<EmberProtogenEntity, ModelEmberProtogen> {
    public static final ResourceLocation DEFAULT_SKIN_LOCATION = ChangedCreature.CCRL("textures/entities/latex/ember_protogen_dragon.png");
    public static final ResourceLocation DEFAULT_LIGHT_SKIN_LOCATION = ChangedCreature.CCRL("textures/entities/latex/ember_protogen_dragon_light.png");

    public EmberProtogenDragonRenderer(EntityRendererProvider.Context context) {
        super(context, new ModelEmberProtogen(context.bakeLayer(ModelEmberProtogen.LAYER_LOCATION)), ArmorLatexMaleWolfModel.MODEL_SET, 0.5f);
        this.addLayer(new LatexParticlesLayer<>(this, this.getModel()));
        this.addLayer(new EmissiveBodyLayer<>(this, DEFAULT_LIGHT_SKIN_LOCATION));
        this.addLayer(TransfurCapeLayer.normalCape(this, context.getModelSet()));
        this.addLayer(GasMaskLayer.forSnouted(this, context.getModelSet()));
    }

    @Override
    public ResourceLocation getTextureLocation(EmberProtogenEntity entity) {
        return DEFAULT_SKIN_LOCATION;
    }

    @Override
    protected void scale(EmberProtogenEntity entity, PoseStack pose, float partialTick) {
        float f = 0.7F;
        pose.scale(f, f, f);
    }
}
