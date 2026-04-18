package org.spanner.clone.universe;

import org.spanner.clone.storage.Tablet;
import java.util.ArrayList;
import java.util.List;

public class Spanserver {
    private String serverId;
    private List<Tablet> tablets;

    public Spanserver(String serverId) {
        this.serverId = serverId;
        this.tablets = new ArrayList<>();
    }

    public void addTablet(Tablet tablet) {
        tablets.add(tablet);
    }
}