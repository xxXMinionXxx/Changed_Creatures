package net.hhdsj.changed_creatures.init;

import net.hhdsj.changed_creatures.capability.IEntityCapability;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

public class ChangedCreatureModCapabilities {
    public static final Capability<IEntityCapability> ENTITY =
        CapabilityManager.get(new CapabilityToken<>() {});


}