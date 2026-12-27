package net.hhdsj.changed_creatures.capability;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

import java.util.List;

public interface IEntityCapability {
    List<String> getDnas();
    void setDnas(List<String> dnas);
    Capability<IEntityCapability> INSTANCE = CapabilityManager.get(new CapabilityToken<>() {});
}
