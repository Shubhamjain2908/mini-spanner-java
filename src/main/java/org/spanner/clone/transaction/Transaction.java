package org.spanner.clone.transaction;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

public class Transaction {
    private final String txId;
    private final AtomicBoolean isActive;
    private long timestamp;

    public Transaction() {
        this.txId = UUID.randomUUID().toString();
        this.isActive = new AtomicBoolean(true);
    }

    public boolean commit() {
        return isActive.compareAndSet(true, false);
    }

    public void abort() {
        isActive.set(false);
    }
}
