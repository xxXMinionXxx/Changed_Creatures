package net.hhdsj.changed_creatures.mixin.changed;

import net.hhdsj.changed_creatures.util.EntityDataHelper;
import net.ltxprogrammer.changed.ability.IAbstractChangedEntity;
import net.ltxprogrammer.changed.entity.variant.TransfurVariant;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(TransfurVariant.class)
public class TransfurVariantMixin {

    @Inject(
            method = "replaceEntity(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/LivingEntity;)Lnet/ltxprogrammer/changed/ability/IAbstractChangedEntity;",
            at = @At("RETURN"),
            remap = false
    )
    private void changed_creatures$copyDnaOnReplace(
            LivingEntity entity,
            LivingEntity cause,
            CallbackInfoReturnable<IAbstractChangedEntity> cir
    ) {
        IAbstractChangedEntity result = cir.getReturnValue();
        if (result == null || result.getEntity() == null) return;
        if (result.getEntity().level().isClientSide()) return;

        List<String> dnas = EntityDataHelper.getDnas(entity);
        if (dnas != null && !dnas.isEmpty()) {
            EntityDataHelper.setDnasAndSync(result.getEntity(), dnas);
        }
    }
}