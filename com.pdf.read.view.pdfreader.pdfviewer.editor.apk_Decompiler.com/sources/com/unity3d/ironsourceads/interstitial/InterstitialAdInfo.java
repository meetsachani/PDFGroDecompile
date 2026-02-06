package com.unity3d.ironsourceads.interstitial;

import com.ironsource.sdk.controller.f;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class InterstitialAdInfo {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f6890b;

    public InterstitialAdInfo(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "instanceId");
        C8255OooO0o0.OooOOO0(str2, f.b.c);
        this.a = str;
        this.f6890b = str2;
    }

    @NotNull
    public final String getAdId() {
        return this.f6890b;
    }

    @NotNull
    public final String getInstanceId() {
        return this.a;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("[instanceId: '");
        sb.append(this.a);
        sb.append("', adId: '");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.f6890b, "']");
    }
}
