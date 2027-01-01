package net.hhdsj.changed_creatures.util;

import net.hhdsj.changed_creatures.capability.IEntityCapability;
import net.hhdsj.changed_creatures.init.ChangedCreatureModCapabilities;
import net.hhdsj.changed_creatures.network.packets.EntityDnaSyncPacket;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.Entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EntityDataHelper {
    public static void setDnasAndSync(Entity entity, List<String> dnas) {
        boolean storedInCapability = entity.getCapability(ChangedCreatureModCapabilities.ENTITY).map(cap -> {
            cap.setDnas(dnas);
            EntityDnaSyncPacket.syncToTrackers(entity, cap.getDnas());
            return true;
        }).orElse(false);

        if (!storedInCapability) {
            if (dnas == null || dnas.isEmpty()) {
                entity.getPersistentData().remove(DNAUtil.getNbtFormDnaPairs());
            } else {
                ListTag listTag = new ListTag();
                for (String dna : dnas) {
                    listTag.add(StringTag.valueOf(dna));
                }
                entity.getPersistentData().put(DNAUtil.getNbtFormDnaPairs(), listTag);
            }
        }
    }

    // 任意端读取
    public static List<String> getDnas(Entity entity) {
        var capability = entity.getCapability(ChangedCreatureModCapabilities.ENTITY);
        if (capability.isPresent()) {
            return capability.map(IEntityCapability::getDnas).orElse(Collections.emptyList());
        }

        CompoundTag persistentData = entity.getPersistentData();
        if (!persistentData.contains(DNAUtil.getNbtFormDnaPairs(), Tag.TAG_LIST)) {
            return Collections.emptyList();
        }
        ListTag listTag = persistentData.getList(DNAUtil.getNbtFormDnaPairs(), Tag.TAG_STRING);
        List<String> dnas = new ArrayList<>(listTag.size());
        for (int i = 0; i < listTag.size(); i++) {
            dnas.add(listTag.getString(i));
        }
        return dnas;
    }
}
