package net.hhdsj.changed_creatures.block;

import io.netty.buffer.Unpooled;
import net.hhdsj.changed_creatures.init.ChangedCreatureBlockEntities;
import net.hhdsj.changed_creatures.init.ChangedCreatureModItems;
import net.hhdsj.changed_creatures.util.DNAUtil;
import net.hhdsj.changed_creatures.world.inventory.DNAWorkbenchMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class DNAWorkBenchEntityBlock extends BlockEntity implements MenuProvider {
    private int workTime = 0;
    private int maxWorkTime = 3200;

    public int getWorkTime() { return workTime; }
    public int getMaxWorkTime() { return maxWorkTime; }
    public void setWorkTime(int t) { this.workTime = t; }
    public void setMaxWorkTime(int t) { this.maxWorkTime = t; }

    private final ItemStackHandler itemHandler = new ItemStackHandler(4) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, @NotNull ItemStack stack) {
            if (slot == 2 || slot == 3)  return false;
            return super.isItemValid(slot, stack);
        }
    };

    private final LazyOptional<ItemStackHandler> handler = LazyOptional.of(() -> itemHandler);

    public DNAWorkBenchEntityBlock(BlockPos pos, BlockState state) {
        super(ChangedCreatureBlockEntities.DNA_WORKBENCH_BLOCK_ENTITY.get(), pos, state);
    }
    public static void tick(Level level, BlockPos pos, BlockState state, DNAWorkBenchEntityBlock be) {
        if (level.isClientSide) return;

        ItemStackHandler handler = be.getItemHandler();
        ItemStack input0 = handler.getStackInSlot(0);
        ItemStack input1 = handler.getStackInSlot(1);
        ItemStack output0 = handler.getStackInSlot(2);
        ItemStack output1 = handler.getStackInSlot(3);

        if (!output0.isEmpty()) {
            be.workTime = 0;
            return;
        }

        ItemStack byproduct = new ItemStack(ChangedCreatureModItems.LATEX_BASE_ITEM.get());
        int capacity = DNAUtil.hasVariant(byproduct) ? 4 : 16;

        // 副产物槽
        if (!output1.isEmpty()) {
            if (!ItemStack.isSameItemSameTags(output1, byproduct)) {
                be.workTime = 0;
                return;
            }
            if (output1.getCount() >= capacity) {
                be.workTime = 0;
                return;
            }
        }

        // 输入合法性
        if (!isValidPair(input0, input1)) {
            be.workTime = 0;
            return;
        }

        // 进度推进
        if (be.workTime < be.maxWorkTime) {
            be.workTime += 100;
            be.setChanged();
            return;
        }

        // 合成
        String variant = DNAUtil.getVariantId(input0);

        ItemStack child = new ItemStack(ChangedCreatureModItems.LATEX_BASE_ITEM.get());
        DNAUtil.inheritDnaPairs(input0, input1, child, level.getRandom());
        DNAUtil.setVariant(child, variant);
        System.out.println(DNAUtil.loadDnaPairs(child));
        handler.setStackInSlot(2, child);

        if (output1.isEmpty()) {
            handler.setStackInSlot(3, byproduct);
        }
        ItemStack remainder = handler.insertItem(3, byproduct, false);
        if (be.workTime >= be.maxWorkTime) {
            System.out.println("craft attempt: in0=" + input0 + " in1=" + input1
                    + " out1=" + output1 + " valid=" + isValidPair(input0, input1));
        }
        if (!remainder.isEmpty()) {
            handler.setStackInSlot(2, ItemStack.EMPTY);
            be.workTime = 0;
            return;
        }

        handler.extractItem(0, 1, false);
        handler.extractItem(1, 1, false);

        be.workTime = 0;
        be.setChanged();
    }

    private static boolean isValidPair(ItemStack a, ItemStack b) {
        if (a.isEmpty() || b.isEmpty()) return false;
        if (a.getItem() != ChangedCreatureModItems.LATEX_BASE_ITEM.get()) return false;
        if (b.getItem() != ChangedCreatureModItems.LATEX_BASE_ITEM.get()) return false;
        String va = DNAUtil.getVariantId(a);
        String vb = DNAUtil.getVariantId(b);
        return va != null && !va.isEmpty() && va.equals(vb);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.changed_creatures.dna_workbench");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inv, Player player) {
        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        buf.writeBlockPos(this.worldPosition);
        return new DNAWorkbenchMenu(id, inv, buf, new ContainerData() {
            @Override public int get(int i) {
                return i == DNAWorkbenchMenu.DATA_WORK_TIME ? workTime : maxWorkTime;
            }
            @Override public void set(int i, int v) {
                if (i == DNAWorkbenchMenu.DATA_WORK_TIME) workTime = v;
                else maxWorkTime = v;
            }
            @Override public int getCount() { return 2; }
        }, this);
    }

    @Override
    public <T> @NotNull LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ITEM_HANDLER) {
            return handler.cast();
        }
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        handler.invalidate();
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put("inventory", itemHandler.serializeNBT());
        tag.putInt("workTime", workTime);
        tag.putInt("maxWorkTime", maxWorkTime);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        if (tag.contains("inventory")) {
            itemHandler.deserializeNBT(tag.getCompound("inventory"));
        }
        workTime = tag.getInt("workTime");
        maxWorkTime = tag.getInt("maxWorkTime");
    }

    public ItemStackHandler getItemHandler() {
        return itemHandler;
    }
}