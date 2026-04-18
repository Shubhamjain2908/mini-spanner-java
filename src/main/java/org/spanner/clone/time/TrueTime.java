package org.spanner.clone.time;

import java.time.Instant;

public class TrueTime {
    private static final long UNCERTAINTY_WINDOW_MS = 10;

    public static class TrueTimeStamp {
        private final Instant earliest;
        private final Instant latest;

        public TrueTimeStamp(Instant earliest, Instant latest) {
            this.earliest = earliest;
            this.latest = latest;
        }
    }

    public TrueTimeStamp now() {
        Instant now = Instant.now();
        return new TrueTimeStamp(
            now.minusMillis(UNCERTAINTY_WINDOW_MS),
            now.plusMillis(UNCERTAINTY_WINDOW_MS)
        );
    }
}
