package com.ping.comed.collect;

public enum BoundType {
    OPEN {
        public BoundType flip() {
            return BoundType.CLOSED;
        }
    },
    CLOSED {
        public BoundType flip() {
            return BoundType.OPEN;
        }
    };

    public static BoundType forBoolean(boolean z) {
        return z ? CLOSED : OPEN;
    }

    public abstract BoundType flip();
}
