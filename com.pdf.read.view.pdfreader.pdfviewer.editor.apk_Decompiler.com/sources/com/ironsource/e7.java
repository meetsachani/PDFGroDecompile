package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdView;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class e7 implements s0<BannerAdView> {
    @NotNull
    private final zv a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final BannerAdLoaderListener f4724b;

    public e7(@NotNull zv zvVar, @NotNull BannerAdLoaderListener bannerAdLoaderListener) {
        C8255OooO0o0.OooOOO0(zvVar, "threadManager");
        C8255OooO0o0.OooOOO0(bannerAdLoaderListener, "publisherListener");
        this.a = zvVar;
        this.f4724b = bannerAdLoaderListener;
    }

    /* access modifiers changed from: private */
    public static final void a(IronSourceError ironSourceError, e7 e7Var) {
        C8255OooO0o0.OooOOO0(ironSourceError, "$error");
        C8255OooO0o0.OooOOO0(e7Var, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("BannerAdLoaderListener.onBannerAdLoadFailed error: " + ironSourceError);
        e7Var.f4724b.onBannerAdLoadFailed(ironSourceError);
    }

    public void onAdLoadFailed(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        this.a.a(new C6530OooOO0o(28, (Object) ironSourceError, (Object) this));
    }

    public void a(@NotNull BannerAdView bannerAdView) {
        C8255OooO0o0.OooOOO0(bannerAdView, "adObject");
        this.a.a(new C6530OooOO0o(27, (Object) bannerAdView, (Object) this));
    }

    /* access modifiers changed from: private */
    public static final void a(BannerAdView bannerAdView, e7 e7Var) {
        C8255OooO0o0.OooOOO0(bannerAdView, "$adObject");
        C8255OooO0o0.OooOOO0(e7Var, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("BannerAdLoaderListener.onBannerAdLoaded adInfo: " + bannerAdView.getAdInfo());
        e7Var.f4724b.onBannerAdLoaded(bannerAdView);
    }
}
