package com.moloco.sdk.internal.client_metrics_data;

import org.jetbrains.annotations.NotNull;

public enum c {
    Reason("reason"),
    AdType("ad_type"),
    Result("result"),
    Country("country"),
    RetryAttempt("attempt"),
    Step("step");
    
    @NotNull
    public final String a;

    /* access modifiers changed from: public */
    c(String str) {
        this.a = str;
    }

    @NotNull
    public final String b() {
        return this.a;
    }
}
