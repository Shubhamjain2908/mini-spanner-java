package org.spanner.clone.storage;

import java.time.Instant;

public class VersionedValue {
    private Object value;
    private long version;
    private Instant timestamp;

    public VersionedValue(Object value, long version, Instant timestamp) {
        this.value = value;
        this.version = version;
        this.timestamp = timestamp;
    }

    public Object getValue() {
        return value;
    }

    public long getVersion() {
        return version;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
