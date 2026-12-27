package net.hhdsj.changed_creatures.mixin.changed;

import net.hhdsj.changed_creatures.util.DnaPairsHolder;
import net.hhdsj.changed_creatures.util.EntityDataHelper;
import net.ltxprogrammer.changed.ability.IAbstractChangedEntity;
import net.ltxprogrammer.changed.block.DroppedSyringe;
import net.ltxprogrammer.changed.block.entity.DroppedSyringeBlockEntity;
import net.ltxprogrammer.changed.entity.ai.LatexAssimilationDecision;
import net.ltxprogrammer.changed.init.ChangedBlockEntities;
import net.ltxprogrammer.changed.process.ProcessTransfur;
import net.ltxprogrammer.changed.util.LevelUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

@Mixin(value = DroppedSyringe.class, remap = false)
public abstract class DroppedSyringeMixin {

    @Shadow(remap = false)
    protected abstract LatexAssimilationDecision<?> makeAssimilationDecision(
            DroppedSyringeBlockEntity blockEntity, LivingEntity target);

    @Inject(method = "entityInside", at = @At("HEAD"), cancellable = true, remap = true)
    private void ccr$entityInside(BlockState state, Level level, BlockPos pos, Entity entity,
                                  CallbackInfo ci) {
        ci.cancel();

        if (!level.isClientSide && entity instanceof LivingEntity livingEntity) {
            if (LevelUtil.isTouchingBlockCollision(level, pos, state, livingEntity)) {
                level.getBlockEntity(pos, ChangedBlockEntities.DROPPED_SYRINGE.get())
                        .ifPresent(blockEntity -> {
                            LatexAssimilationDecision<?> decision =
                                    this.makeAssimilationDecision(blockEntity, livingEntity);
                            AtomicReference<IAbstractChangedEntity> newEntityRef = new AtomicReference<>();
                            decision = decision.appendTransfurListener(newEntityRef::set);

                            if (ProcessTransfur.progressTransfur(livingEntity, decision)) {
                                if (blockEntity instanceof DnaPairsHolder holder) {
                                    List<String> pairs = holder.ccr$getDnaPairs();
                                    if (pairs != null && !pairs.isEmpty()) {
                                        IAbstractChangedEntity newEntity = newEntityRef.get();
                                        LivingEntity target = (newEntity != null && newEntity.getEntity() != null)
                                                ? newEntity.getEntity()
                                                : livingEntity;
                                        EntityDataHelper.setDnasAndSync(target, pairs);
                                    }
                                }
                                level.removeBlock(pos, false);
                            }
                        });
            }
        }
    }
}