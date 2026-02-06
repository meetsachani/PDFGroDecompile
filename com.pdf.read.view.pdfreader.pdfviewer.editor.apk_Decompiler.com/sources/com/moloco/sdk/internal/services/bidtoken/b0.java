package com.moloco.sdk.internal.services.bidtoken;

public enum b0 {
    NEEDS_REFRESH,
    EXPIRING,
    NO_REFRESH_NEEDED;

    public final boolean b() {
        return this == EXPIRING || this == NO_REFRESH_NEEDED;
    }
}
