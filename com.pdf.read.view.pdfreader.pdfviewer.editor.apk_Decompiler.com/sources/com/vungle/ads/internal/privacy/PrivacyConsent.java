package com.vungle.ads.internal.privacy;

import org.jetbrains.annotations.NotNull;

public enum PrivacyConsent {
    OPT_IN("opted_in"),
    OPT_OUT("opted_out");
    
    @NotNull
    private final String value;

    private PrivacyConsent(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
