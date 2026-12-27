package net.hhdsj.changed_creatures.mixin.changed;

import net.hhdsj.changed_creatures.util.DNAUtil;
import net.hhdsj.changed_creatures.util.DnaPairsHolder;
import net.ltxprogrammer.changed.block.entity.DroppedSyringeBlockEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Mixin(value = DroppedSyringeBlockEntity.class, remap = false)
public abstract class DroppedSyringeBlockEntityMixin implements DnaPairsHolder {

    @Unique
    private List<String> ccr$dnaPairs = Collections.emptyList();

    @Override
    public List<String> ccr$getDnaPairs() {
        return this.ccr$dnaPairs;
    }

    @Override
    public void ccr$setDnaPairs(List<String> pairs) {
        this.ccr$dnaPairs = pairs == null ? Collections.emptyList() : pairs;
        ((BlockEntity)(Object) this).setChanged();
    }

    @Inject(method = "saveAdditional", at = @At("TAIL"), remap = true)
    private void ccr$saveAdditional(CompoundTag tag, CallbackInfo ci) {
        if (ccr$dnaPairs.isEmpty()) return;
        CompoundTag dnaTag = new CompoundTag();
        for (int i = 0; i < ccr$dnaPairs.size(); i++) {
            String v = ccr$dnaPairs.get(i);
            dnaTag.putString("pair_" + i, v == null ? "" : v);
        }
        tag.put(DNAUtil.getNbtFormDnaPairs(), dnaTag);
    }

    @Inject(method = "load", at = @At("TAIL"), remap = true)
    private void ccr$load(CompoundTag tag, CallbackInfo ci) {
        if (!tag.contains(DNAUtil.getNbtFormDnaPairs(), Tag.TAG_COMPOUND)) return;
        CompoundTag dnaTag = tag.getCompound(DNAUtil.getNbtFormDnaPairs());
        List<String> pairs = new ArrayList<>(DNAUtil.DNA_SLOT_COUNT);
        for (int i = 0; i < DNAUtil.DNA_SLOT_COUNT; i++) {
            pairs.add(dnaTag.getString("pair_" + i));
        }
        this.ccr$dnaPairs = pairs;
    }

    @Inject(method = "getSyringe", at = @At("RETURN"), cancellable = true)
    private void ccr$getSyringe(CallbackInfoReturnable<ItemStack> cir) {
        ItemStack syringe = cir.getReturnValue();
        if (!ccr$dnaPairs.isEmpty()) {
            DNAUtil.saveDnaPairs(syringe, ccr$dnaPairs);
        }
        cir.setReturnValue(syringe);
    }
}