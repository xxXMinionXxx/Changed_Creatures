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
    public static final int MODE_FUSION = 0;
    public static final int MODE_MUTATION = 1;
    private int workTime = 0;
    private int maxWorkTime = 3200;
    private int workMode = MODE_FUSION;

    public int getWorkTime() { return workTime; }
    public int getMaxWorkTime() { return maxWorkTime; }
    public void setWorkTime(int t) { this.workTime = t; }
    public void setMaxWorkTime(int t) { this.maxWorkTime = t; }
    public int getWorkMode() { return workMode; }

    public void toggleWorkMode() {
        workMode = workMode == MODE_FUSION ? MODE_MUTATION : MODE_FUSION;
        workTime = 0;
        setChanged();
    }

    private final ItemStackHandler itemHandler = new ItemStackHandler(4) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, @NotNull ItemStack stack) {
            return (slot == 0 || slot == 1)
                    && stack.is(ChangedCreatureModItems.LATEX_BASE_ITEM.get());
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
        int capacity = byproduct.getMaxStackSize();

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
        if (!isValidPair(input0, input1, be.workMode)) {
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
        ItemStack child;
        if (be.workMode == MODE_FUSION) {
            child = new ItemStack(ChangedCreatureModItems.LATEX_BASE_ITEM.get());
            DNAUtil.inheritDnaPairs(input0, input1, child, level.getRandom());
            DNAUtil.setVariant(child, DNAUtil.getVariantId(input0));
        } else {
            child = input0.copy();
            child.setCount(1);
            DNAUtil.mutateDnaPairs(child, level.getRandom(), 0.005f, 0.01f);
        }
        handler.setStackInSlot(2, child);
        if (output1.isEmpty()) {
            handler.setStackInSlot(3, byproduct);
        } else {
            ItemStack updatedByproduct = output1.copy();
            updatedByproduct.grow(1);
            handler.setStackInSlot(3, updatedByproduct);
        }

        handler.extractItem(0, 1, false);
        handler.extractItem(1, 1, false);

        be.workTime = 0;
        be.setChanged();
    }

    private static boolean isValidPair(ItemStack a, ItemStack b, int mode) {
        if (a.isEmpty() || b.isEmpty()) return false;
        if (a.getItem() != ChangedCreatureModItems.LATEX_BASE_ITEM.get()) return false;
        if (b.getItem() != ChangedCreatureModItems.LATEX_BASE_ITEM.get()) return false;
        String va = DNAUtil.getVariantId(a);
        String vb = DNAUtil.getVariantId(b);
        if (va == null || vb == null) return false;
        if (mode == MODE_MUTATION) return DNAUtil.hasDnaPairs(a);
        return mode == MODE_FUSION && va.equals(vb);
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
                return switch (i) {
                    case DNAWorkbenchMenu.DATA_WORK_TIME -> workTime;
                    case DNAWorkbenchMenu.DATA_MAX_WORK_TIME -> maxWorkTime;
                    case DNAWorkbenchMenu.DATA_WORK_MODE -> workMode;
                    default -> 0;
                };
            }
            @Override public void set(int i, int v) {
                switch (i) {
                    case DNAWorkbenchMenu.DATA_WORK_TIME -> workTime = v;
                    case DNAWorkbenchMenu.DATA_MAX_WORK_TIME -> maxWorkTime = v;
                    case DNAWorkbenchMenu.DATA_WORK_MODE ->
                            workMode = v == MODE_MUTATION ? MODE_MUTATION : MODE_FUSION;
                }
            }
            @Override public int getCount() { return 3; }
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
        tag.putInt("workMode", workMode);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        if (tag.contains("inventory")) {
            itemHandler.deserializeNBT(tag.getCompound("inventory"));
        }
        workTime = tag.getInt("workTime");
        maxWorkTime = tag.getInt("maxWorkTime");
        workMode = tag.getInt("workMode") == MODE_MUTATION ? MODE_MUTATION : MODE_FUSION;
    }

    public ItemStackHandler getItemHandler() {
        return itemHandler;
    }
}