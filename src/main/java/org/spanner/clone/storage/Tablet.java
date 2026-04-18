package org.spanner.clone.storage;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Tablet {
    private String tabletId;
    private ConcurrentHashMap<String, List<VersionedValue>> data;

    public Tablet(String tabletId) {
        this.tabletId = tabletId;
        this.data = new ConcurrentHashMap<>();
    }
}
