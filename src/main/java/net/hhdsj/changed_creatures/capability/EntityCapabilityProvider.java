package net.hhdsj.changed_creatures.capability;

import net.hhdsj.changed_creatures.util.DNAUtil;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

import java.util.ArrayList;
import java.util.List;

public class EntityCapabilityProvider implements ICapabilitySerializable<CompoundTag> {
    private final EntityCapabilityImpl impl = new EntityCapabilityImpl();
    private final LazyOptional<IEntityCapability> optional = LazyOptional.of(() -> impl);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        return IEntityCapability.INSTANCE.orEmpty(cap, optional);
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        ListTag listTag = new ListTag();
        for (String s : impl.getDnas()) {
            listTag.add(StringTag.valueOf(s));
        }
        tag.put(DNAUtil.getNbtFormDnaPairs(), listTag);
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        ListTag listTag = nbt.getList(DNAUtil.getNbtFormDnaPairs(), Tag.TAG_STRING);
        List<String> list = new ArrayList<>();
        for (int i = 0; i < listTag.size(); i++) {
            list.add(listTag.getString(i));
        }
        impl.setDnas(list);
    }
}