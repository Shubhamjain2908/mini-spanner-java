package org.spanner.clone.universe;

import java.util.ArrayList;
import java.util.List;

public class UniverseManager {
    private List<Zone> zones;
    private List<Spanserver> servers;

    public UniverseManager() {
        this.zones = new ArrayList<>();
        this.servers = new ArrayList<>();
    }

    public void addZone(Zone zone) {
        zones.add(zone);
    }

    public void addSpanserver(Spanserver server) {
        servers.add(server);
    }
}
