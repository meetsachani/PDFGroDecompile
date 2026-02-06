package com.unity3d.ironsourceads.banner;

import android.content.Context;
import android.os.Bundle;
import com.ironsource.ap;
import com.ironsource.ar;
import com.ironsource.jk;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.ironsourceads.AdSize;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BannerAdRequest {
    @NotNull
    private final Context a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f6886b;
    @NotNull
    private final String c;
    @NotNull
    private final AdSize d;
    @Nullable
    private final Bundle e;
    @NotNull
    private final ar f;
    @NotNull
    private final String g;

    public static final class Builder {
        @NotNull
        private final Context a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f6887b;
        @NotNull
        private final String c;
        @NotNull
        private final AdSize d;
        @Nullable
        private Bundle e;

        public Builder(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull AdSize adSize) {
            C8255OooO0o0.OooOOO0(context, "context");
            C8255OooO0o0.OooOOO0(str, "instanceId");
            C8255OooO0o0.OooOOO0(str2, "adm");
            C8255OooO0o0.OooOOO0(adSize, "size");
            this.a = context;
            this.f6887b = str;
            this.c = str2;
            this.d = adSize;
        }

        @NotNull
        public final BannerAdRequest build() {
            IronLog ironLog = IronLog.API;
            ironLog.info("instanceId: " + this.f6887b + ", size: " + this.d.getSizeDescription());
            return new BannerAdRequest(this.a, this.f6887b, this.c, this.d, this.e, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final String getAdm() {
            return this.c;
        }

        @NotNull
        public final Context getContext() {
            return this.a;
        }

        @NotNull
        public final String getInstanceId() {
            return this.f6887b;
        }

        @NotNull
        public final AdSize getSize() {
            return this.d;
        }

        @NotNull
        public final Builder withExtraParams(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "extraParams");
            this.e = bundle;
            return this;
        }
    }

    private BannerAdRequest(Context context, String str, String str2, AdSize adSize, Bundle bundle) {
        this.a = context;
        this.f6886b = str;
        this.c = str2;
        this.d = adSize;
        this.e = bundle;
        this.f = new ap(str);
        String b2 = jk.b();
        C8255OooO0o0.OooOO0o(b2, "generateMultipleUniqueInstanceId()");
        this.g = b2;
    }

    @NotNull
    public final String getAdId$mediationsdk_release() {
        return this.g;
    }

    @NotNull
    public final String getAdm() {
        return this.c;
    }

    @NotNull
    public final Context getContext() {
        return this.a;
    }

    @Nullable
    public final Bundle getExtraParams() {
        return this.e;
    }

    @NotNull
    public final String getInstanceId() {
        return this.f6886b;
    }

    @NotNull
    public final ar getProviderName$mediationsdk_release() {
        return this.f;
    }

    @NotNull
    public final AdSize getSize() {
        return this.d;
    }

    public /* synthetic */ BannerAdRequest(Context context, String str, String str2, AdSize adSize, Bundle bundle, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context, str, str2, adSize, bundle);
    }
}
