package net.hhdsj.changed_creatures.util;

import net.hhdsj.changed_creatures.capability.IEntityCapability;
import net.hhdsj.changed_creatures.init.ChangedCreatureModCapabilities;
import net.hhdsj.changed_creatures.network.packets.EntityDnaSyncPacket;
import net.minecraft.world.entity.Entity;

import java.util.Collections;
import java.util.List;

public class EntityDataHelper {
    public static void setDnasAndSync(Entity entity, List<String> dnas) {
        entity.getCapability(ChangedCreatureModCapabilities.ENTITY).ifPresent(cap -> {
            cap.setDnas(dnas);
            EntityDnaSyncPacket.syncToTrackers(entity, cap.getDnas());
        });
    }

    // 任意端读取
    public static List<String> getDnas(Entity entity) {
        return entity.getCapability(ChangedCreatureModCapabilities.ENTITY)
                .map(IEntityCapability::getDnas)
                .orElse(Collections.emptyList());
    }
}
