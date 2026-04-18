package org.spanner.clone.universe;

import java.util.ArrayList;
import java.util.List;

public class Zone {
    private String zoneId;
    private List<Spanserver> servers;

    public Zone(String zoneId) {
        this.zoneId = zoneId;
        this.servers = new ArrayList<>();
    }

    public void addServer(Spanserver server) {
        servers.add(server);
    }
}
