package com.ironsource;

import android.webkit.JavascriptInterface;
import com.ironsource.mediationsdk.IronSource;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class hv {
    @NotNull
    private final dv a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final iv f4826b;
    @NotNull
    private final oi c;

    public hv(@NotNull dv dvVar, @NotNull oi oiVar, @NotNull iv ivVar) {
        C8255OooO0o0.OooOOO0(dvVar, "adsManager");
        C8255OooO0o0.OooOOO0(oiVar, "uiLifeCycleListener");
        C8255OooO0o0.OooOOO0(ivVar, "javaScriptEvaluator");
        this.a = dvVar;
        this.f4826b = ivVar;
        this.c = oiVar;
    }

    private final void a(String str, IronSource.AD_UNIT ad_unit, List<? extends Object> list) {
        this.f4826b.a(str, ad_unit, list);
    }

    @JavascriptInterface
    public final void addBannerAdToScreen(double d) {
        this.a.a().a(d);
    }

    @JavascriptInterface
    public final void closeTestSuite() {
        destroyBannerAd();
        this.c.onClosed();
    }

    @JavascriptInterface
    public final void destroyBannerAd() {
        this.a.a().b();
    }

    @JavascriptInterface
    public final void isInterstitialReady() {
        a("isInterstitialReady", IronSource.AD_UNIT.INTERSTITIAL, vv.a.a(Boolean.valueOf(this.a.b().e())));
    }

    @JavascriptInterface
    public final void isRewardedVideoReady() {
        a("isRewardedVideoReady", IronSource.AD_UNIT.REWARDED_VIDEO, vv.a.a(Boolean.valueOf(this.a.c().a())));
    }

    @JavascriptInterface
    public final void loadBannerAd(@Nullable String str, @NotNull String str2, boolean z, boolean z2, @NotNull String str3, int i, int i2) {
        C8255OooO0o0.OooOOO0(str2, "adNetwork");
        C8255OooO0o0.OooOOO0(str3, "description");
        this.a.a().a(new jv(str2, z, Boolean.valueOf(z2), str), str3, i, i2);
    }

    @JavascriptInterface
    public final void loadInterstitialAd(@Nullable String str, @NotNull String str2, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(str2, "adNetwork");
        this.a.b().a(new jv(str2, z, Boolean.valueOf(z2), str));
    }

    @JavascriptInterface
    public final void loadRewardedVideoAd(@Nullable String str, @NotNull String str2, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(str2, "adNetwork");
        this.a.c().b(new jv(str2, z, Boolean.valueOf(z2), str));
    }

    @JavascriptInterface
    public final void onDataLoaded() {
        this.c.onUIReady();
    }

    @JavascriptInterface
    public final void showInterstitialAd() {
        this.a.b().c();
    }

    @JavascriptInterface
    public final void showRewardedVideoAd() {
        this.a.c().d();
    }

    @JavascriptInterface
    public final void loadBannerAd(@NotNull String str, boolean z, boolean z2, @NotNull String str2, int i, int i2) {
        C8255OooO0o0.OooOOO0(str, "adNetwork");
        C8255OooO0o0.OooOOO0(str2, "description");
        loadBannerAd((String) null, str, z, z2, str2, i, i2);
    }

    @JavascriptInterface
    public final void loadInterstitialAd(@NotNull String str, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(str, "adNetwork");
        loadInterstitialAd((String) null, str, z, z2);
    }

    @JavascriptInterface
    public final void loadRewardedVideoAd(@NotNull String str, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(str, "adNetwork");
        loadRewardedVideoAd((String) null, str, z, z2);
    }
}
