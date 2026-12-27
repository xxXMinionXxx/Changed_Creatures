package net.hhdsj.changed_creatures.capability;

import java.util.ArrayList;
import java.util.List;

public class EntityCapabilityImpl implements IEntityCapability {
    private List<String> strings = new ArrayList<>();

    @Override
    public List<String> getDnas() {
        return strings;
    }

    @Override
    public void setDnas(List<String> strings) {
        this.strings = strings != null ? new ArrayList<>(strings) : new ArrayList<>();
    }
}