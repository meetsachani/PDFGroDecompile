package com.unity3d.ironsourceads.interstitial;

import android.os.Bundle;
import com.ironsource.ap;
import com.ironsource.ar;
import com.ironsource.jk;
import com.ironsource.mediationsdk.logger.IronLog;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InterstitialAdRequest {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f6891b;
    @Nullable
    private final Bundle c;
    @NotNull
    private final ar d;
    @NotNull
    private final String e;

    public static final class Builder {
        @NotNull
        private final String a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f6892b;
        @Nullable
        private Bundle c;

        public Builder(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "instanceId");
            C8255OooO0o0.OooOOO0(str2, "adm");
            this.a = str;
            this.f6892b = str2;
        }

        @NotNull
        public final InterstitialAdRequest build() {
            IronLog ironLog = IronLog.API;
            ironLog.info("instanceId: " + this.a);
            return new InterstitialAdRequest(this.a, this.f6892b, this.c, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final String getAdm() {
            return this.f6892b;
        }

        @NotNull
        public final String getInstanceId() {
            return this.a;
        }

        @NotNull
        public final Builder withExtraParams(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "extraParams");
            this.c = bundle;
            return this;
        }
    }

    private InterstitialAdRequest(String str, String str2, Bundle bundle) {
        this.a = str;
        this.f6891b = str2;
        this.c = bundle;
        this.d = new ap(str);
        String b2 = jk.b();
        C8255OooO0o0.OooOO0o(b2, "generateMultipleUniqueInstanceId()");
        this.e = b2;
    }

    @NotNull
    public final String getAdId$mediationsdk_release() {
        return this.e;
    }

    @NotNull
    public final String getAdm() {
        return this.f6891b;
    }

    @Nullable
    public final Bundle getExtraParams() {
        return this.c;
    }

    @NotNull
    public final String getInstanceId() {
        return this.a;
    }

    @NotNull
    public final ar getProviderName$mediationsdk_release() {
        return this.d;
    }

    public /* synthetic */ InterstitialAdRequest(String str, String str2, Bundle bundle, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2, bundle);
    }
}
