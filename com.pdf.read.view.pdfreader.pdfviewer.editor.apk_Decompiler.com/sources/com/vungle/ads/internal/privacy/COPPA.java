package com.vungle.ads.internal.privacy;

import org.jetbrains.annotations.Nullable;

public enum COPPA {
    COPPA_ENABLED(Boolean.TRUE),
    COPPA_DISABLED(Boolean.FALSE),
    COPPA_NOTSET((String) null);
    
    @Nullable
    private final Boolean value;

    private COPPA(Boolean bool) {
        this.value = bool;
    }

    @Nullable
    public final Boolean getValue() {
        return this.value;
    }
}
