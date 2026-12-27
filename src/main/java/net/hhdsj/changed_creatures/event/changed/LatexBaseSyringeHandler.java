package net.hhdsj.changed_creatures.event.changed;

import net.hhdsj.changed_creatures.item.LatexBaseItem;
import net.hhdsj.changed_creatures.util.DNAUtil;
import net.ltxprogrammer.changed.init.ChangedItems;
import net.ltxprogrammer.changed.item.LatexSyringe;
import net.ltxprogrammer.changed.item.Syringe;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.ItemStackedOnOtherEvent;

import java.util.List;

//@Mod.EventBusSubscriber(modid = ChangedCreature.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class LatexBaseSyringeHandler {

    //@SubscribeEvent
    public static void onItemStackedOnOther(ItemStackedOnOtherEvent event) {
        if (event.getClickAction() != ClickAction.SECONDARY) return;

        Player player = event.getPlayer();
        if (player.level().isClientSide) return;

        ItemStack carried = event.getCarriedItem();// 光标上的注射器
        ItemStack target  = event.getStackedOnItem();// 槽位里的 LatexBase
        System.out.println("Run 0 ok");
        if (!(carried.getItem() instanceof LatexBaseItem)) return;
        System.out.println("Run 1 ok");
        if (!(target.getItem() instanceof Syringe)
                && !(target.getItem() instanceof LatexSyringe)) return;
        System.out.println("Run 2 ok");
        if (handleInteraction(player, event, carried, target)) {
            event.setCanceled(true);
        }
    }

    private static boolean handleInteraction(Player player, ItemStackedOnOtherEvent event,
                                             ItemStack carried, ItemStack target) {
        CompoundTag syrTag = carried.getTag();
        String syrForm = (syrTag != null && syrTag.contains("form", Tag.TAG_STRING))
                ? syrTag.getString("form") : "";
        boolean syrHasForm = !syrForm.isEmpty();

        boolean baseHasVariant = DNAUtil.hasVariant(target);
        boolean baseIsEmpty = !baseHasVariant && !DNAUtil.hasDnaPairs(target);

        if (baseHasVariant && !syrHasForm) {
            System.out.println("Run 4 ok");
            return collectFromBase(player, event, carried, target);
        }
        if (syrHasForm && baseIsEmpty) {
            System.out.println("Run 5 ok");
            return transferToBase(player, event, carried, target, syrForm);
        }
        return false;
    }

    private static boolean collectFromBase(Player player, ItemStackedOnOtherEvent event,
                                           ItemStack carried, ItemStack target) {
        String form = DNAUtil.getVariantId(target);
        if (form == null) return false;
        ResourceLocation rl = ResourceLocation.tryParse(form);
        if (rl == null) return false;

        List<String> dnaPairs = DNAUtil.loadDnaPairs(target);

        ItemStack newSyringe = new ItemStack(ChangedItems.LATEX_SYRINGE.get(), 1);
        Syringe.setUnpureVariant(newSyringe, rl);// 写 form + safe=false
        DNAUtil.saveDnaPairs(newSyringe, dnaPairs);// 写 form_dna_pairs

        replaceCarried(player, event, carried, newSyringe);
        clearOneBase(player, target);
        return true;
    }

    private static boolean transferToBase(Player player, ItemStackedOnOtherEvent event,
                                          ItemStack carried, ItemStack target, String syrForm) {

        ResourceLocation rl = ResourceLocation.tryParse(syrForm);
        if (rl == null) return false;
        System.out.println("Run 6 ok");
        List<String> dnaPairs = DNAUtil.loadDnaPairs(carried);
        writeOneBase(player, target, syrForm, dnaPairs);

        ItemStack emptySyringe = new ItemStack(ChangedItems.SYRINGE.get(), 1);
        replaceCarried(player, event, carried, emptySyringe);
        return true;
    }

    private static void replaceCarried(Player player, ItemStackedOnOtherEvent event,
                                       ItemStack carried, ItemStack newStack) {
        if (carried.getCount() > 1) {
            carried.shrink(1);
            giveOrDrop(player, newStack);
        } else {
            var access = event.getCarriedSlotAccess();
            if (access != null) {
                access.set(newStack);
            } else {
                carried.setCount(0);
                giveOrDrop(player, newStack);
            }
        }
    }

    private static void clearOneBase(Player player, ItemStack target) {
        if (target.getCount() > 1) {
            ItemStack blank = target.copy();
            blank.setCount(1);
            DNAUtil.saveEmptyDnaPairs(blank);
            DNAUtil.setVariant(blank, null);
            target.shrink(1);
            giveOrDrop(player, blank);
        } else {
            DNAUtil.saveEmptyDnaPairs(target);
            DNAUtil.setVariant(target, null);
        }
    }

    private static void writeOneBase(Player player, ItemStack target,
                                     String form, List<String> dnaPairs) {
        if (target.getCount() > 1) {
            ItemStack newBase = target.copy();
            newBase.setCount(1);
            DNAUtil.saveDnaPairs(newBase, dnaPairs);
            DNAUtil.setVariant(newBase, form);
            target.shrink(1);
            giveOrDrop(player, newBase);
        } else {
            DNAUtil.saveDnaPairs(target, dnaPairs);
            DNAUtil.setVariant(target, form);
        }
    }

    private static void giveOrDrop(Player player, ItemStack stack) {
        if (stack.isEmpty()) return;
        if (!player.getInventory().add(stack)) {
            player.drop(stack, false);
        }
    }
}