package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class rv {
    @NotNull
    private final iv a;

    public static final class a implements LevelPlayInterstitialListener {
        final /* synthetic */ rv a;

        public a(rv rvVar) {
            this.a = rvVar;
        }

        public void onAdClicked(@Nullable AdInfo adInfo) {
            this.a.a(sv.f, IronSource.AD_UNIT.INTERSTITIAL, vv.a.a(adInfo));
        }

        public void onAdClosed(@Nullable AdInfo adInfo) {
            this.a.a(sv.g, IronSource.AD_UNIT.INTERSTITIAL, vv.a.a(adInfo));
        }

        public void onAdLoadFailed(@Nullable IronSourceError ironSourceError) {
            this.a.a(sv.f5225b, IronSource.AD_UNIT.INTERSTITIAL, vv.a.a(ironSourceError != null ? ironSourceError.getErrorMessage() : null));
        }

        public void onAdOpened(@Nullable AdInfo adInfo) {
            this.a.a(sv.c, IronSource.AD_UNIT.INTERSTITIAL, vv.a.a(adInfo));
        }

        public void onAdReady(@Nullable AdInfo adInfo) {
            this.a.a(sv.a, IronSource.AD_UNIT.INTERSTITIAL, vv.a.a(adInfo));
        }

        public void onAdShowFailed(@Nullable IronSourceError ironSourceError, @Nullable AdInfo adInfo) {
            this.a.a(sv.e, IronSource.AD_UNIT.INTERSTITIAL, vv.a.a(ironSourceError != null ? ironSourceError.getErrorMessage() : null, adInfo));
        }

        public void onAdShowSucceeded(@Nullable AdInfo adInfo) {
            this.a.a(sv.d, IronSource.AD_UNIT.INTERSTITIAL, vv.a.a(adInfo));
        }
    }

    public static final class b implements LevelPlayRewardedVideoManualListener, LevelPlayRewardedVideoListener {
        final /* synthetic */ rv a;

        public b(rv rvVar) {
            this.a = rvVar;
        }

        public void onAdAvailable(@Nullable AdInfo adInfo) {
            this.a.a(sv.h, IronSource.AD_UNIT.REWARDED_VIDEO, vv.a.a(adInfo));
        }

        public void onAdClicked(@Nullable Placement placement, @Nullable AdInfo adInfo) {
            this.a.a(sv.f, IronSource.AD_UNIT.REWARDED_VIDEO, vv.a.a(qv.a.a(placement), adInfo));
        }

        public void onAdClosed(@Nullable AdInfo adInfo) {
            this.a.a(sv.g, IronSource.AD_UNIT.REWARDED_VIDEO, vv.a.a(adInfo));
        }

        public void onAdLoadFailed(@Nullable IronSourceError ironSourceError) {
            this.a.a(sv.f5225b, IronSource.AD_UNIT.REWARDED_VIDEO, vv.a.a(ironSourceError != null ? ironSourceError.getErrorMessage() : null));
        }

        public void onAdOpened(@Nullable AdInfo adInfo) {
            this.a.a(sv.c, IronSource.AD_UNIT.REWARDED_VIDEO, vv.a.a(adInfo));
        }

        public void onAdReady(@Nullable AdInfo adInfo) {
            this.a.a(sv.a, IronSource.AD_UNIT.REWARDED_VIDEO, vv.a.a(adInfo));
        }

        public void onAdRewarded(@Nullable Placement placement, @Nullable AdInfo adInfo) {
            this.a.a(sv.i, IronSource.AD_UNIT.REWARDED_VIDEO, vv.a.a(qv.a.a(placement), adInfo));
        }

        public void onAdShowFailed(@Nullable IronSourceError ironSourceError, @Nullable AdInfo adInfo) {
            this.a.a(sv.e, IronSource.AD_UNIT.REWARDED_VIDEO, vv.a.a(ironSourceError != null ? ironSourceError.getErrorMessage() : null, adInfo));
        }

        public void onAdUnavailable() {
            this.a.a(sv.n, IronSource.AD_UNIT.REWARDED_VIDEO, vv.a.a(new Object[0]));
        }
    }

    public static final class c implements LevelPlayBannerListener {
        final /* synthetic */ rv a;

        public c(rv rvVar) {
            this.a = rvVar;
        }

        public void onAdClicked(@Nullable AdInfo adInfo) {
            this.a.a(sv.f, IronSource.AD_UNIT.BANNER, vv.a.a(adInfo));
        }

        public void onAdLeftApplication(@Nullable AdInfo adInfo) {
            this.a.a(sv.k, IronSource.AD_UNIT.BANNER, vv.a.a(adInfo));
        }

        public void onAdLoadFailed(@Nullable IronSourceError ironSourceError) {
            this.a.a(sv.f5225b, IronSource.AD_UNIT.BANNER, vv.a.a(ironSourceError != null ? ironSourceError.getErrorMessage() : null));
        }

        public void onAdLoaded(@Nullable AdInfo adInfo) {
            this.a.a(sv.j, IronSource.AD_UNIT.BANNER, vv.a.a(adInfo));
        }

        public void onAdScreenDismissed(@Nullable AdInfo adInfo) {
            this.a.a(sv.m, IronSource.AD_UNIT.BANNER, vv.a.a(adInfo));
        }

        public void onAdScreenPresented(@Nullable AdInfo adInfo) {
            this.a.a(sv.l, IronSource.AD_UNIT.BANNER, vv.a.a(adInfo));
        }
    }

    public rv(@NotNull iv ivVar) {
        C8255OooO0o0.OooOOO0(ivVar, "javaScriptEvaluator");
        this.a = ivVar;
    }

    private final void b() {
        qv qvVar = qv.a;
        qvVar.a((LevelPlayInterstitialListener) null);
        qvVar.a((LevelPlayRewardedVideoBaseListener) null);
        qvVar.a((LevelPlayBannerListener) null);
    }

    private final void c() {
        qv.a.i();
    }

    public final void a() {
        b();
        c();
    }

    public final void d() {
        qv qvVar = qv.a;
        qvVar.a((LevelPlayInterstitialListener) new a(this));
        qvVar.a((LevelPlayRewardedVideoBaseListener) new b(this));
        qvVar.a((LevelPlayBannerListener) new c(this));
    }

    /* access modifiers changed from: private */
    public final void a(String str, IronSource.AD_UNIT ad_unit, List<? extends Object> list) {
        this.a.a(str, ad_unit, list);
    }
}
