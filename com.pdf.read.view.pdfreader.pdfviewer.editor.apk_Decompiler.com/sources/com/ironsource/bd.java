package com.ironsource;

import com.ironsource.d9;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class bd implements np {
    @Nullable
    private cd a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<dd> f4647b = new WeakReference<>((Object) null);

    public static final class a {
        @NotNull
        public static final a a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f4648b = "impressions";

        private a() {
        }
    }

    public final void a(@NotNull cd cdVar) {
        C8255OooO0o0.OooOOO0(cdVar, "loadListener");
        this.a = cdVar;
    }

    public void onInterstitialAdRewarded(@Nullable String str, int i) {
        dd ddVar = this.f4647b.get();
        if (ddVar != null) {
            ddVar.onAdInstanceDidReward(str, i);
        }
    }

    public void onInterstitialClick() {
        dd ddVar = this.f4647b.get();
        if (ddVar != null) {
            ddVar.onAdInstanceDidClick();
        }
    }

    public void onInterstitialClose() {
        dd ddVar = this.f4647b.get();
        if (ddVar != null) {
            ddVar.onAdInstanceDidDismiss();
        }
    }

    public void onInterstitialEventNotificationReceived(@Nullable String str, @Nullable JSONObject jSONObject) {
        dd ddVar;
        if (C8255OooO0o0.OooO0o(str, "impressions") && (ddVar = this.f4647b.get()) != null) {
            ddVar.onAdInstanceDidBecomeVisible();
        }
    }

    public void onInterstitialInitFailed(@Nullable String str) {
    }

    public void onInterstitialInitSuccess() {
    }

    public void onInterstitialLoadFailed(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "description");
        cd cdVar = this.a;
        if (cdVar != null) {
            cdVar.a(str);
        }
    }

    public void onInterstitialLoadSuccess(@NotNull zj zjVar) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        cd cdVar = this.a;
        if (cdVar != null) {
            cdVar.a(zjVar);
        }
    }

    public void onInterstitialOpen() {
        dd ddVar = this.f4647b.get();
        if (ddVar != null) {
            ddVar.onAdInstanceDidShow();
        }
    }

    public void onInterstitialShowFailed(@Nullable String str) {
        dd ddVar = this.f4647b.get();
        if (ddVar != null) {
            ddVar.a(str);
        }
    }

    public void onInterstitialShowSuccess() {
    }

    public final void a(@NotNull dd ddVar) {
        C8255OooO0o0.OooOOO0(ddVar, "showListener");
        this.f4647b = new WeakReference<>(ddVar);
    }
}
