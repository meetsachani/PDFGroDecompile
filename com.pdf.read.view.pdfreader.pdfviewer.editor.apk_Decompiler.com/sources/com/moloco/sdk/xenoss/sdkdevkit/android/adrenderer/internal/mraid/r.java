package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import org.jetbrains.annotations.NotNull;

public enum r {
    Inline("inline"),
    Interstitial("interstitial");
    
    @NotNull
    public final String a;

    /* access modifiers changed from: public */
    r(String str) {
        this.a = str;
    }

    @NotNull
    public final String b() {
        return this.a;
    }
}
