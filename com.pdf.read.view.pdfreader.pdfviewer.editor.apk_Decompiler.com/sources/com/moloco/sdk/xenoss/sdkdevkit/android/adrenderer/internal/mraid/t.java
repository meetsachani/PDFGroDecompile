package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import org.jetbrains.annotations.NotNull;

public enum t {
    Loading("loading"),
    Default("default"),
    Resized("resized"),
    Expanded("expanded"),
    Hidden("hidden");
    
    @NotNull
    public final String a;

    /* access modifiers changed from: public */
    t(String str) {
        this.a = str;
    }

    @NotNull
    public final String b() {
        return this.a;
    }
}
