package com.unity3d.ironsourceads.interstitial;

import android.app.Activity;
import com.ironsource.jj;
import com.ironsource.kj;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InterstitialAd implements kj {
    @NotNull
    private final jj a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private InterstitialAdListener f6889b;

    public InterstitialAd(@NotNull jj jjVar) {
        C8255OooO0o0.OooOOO0(jjVar, "interstitialAdInternal");
        this.a = jjVar;
        jjVar.a((kj) this);
    }

    @NotNull
    public final InterstitialAdInfo getAdInfo() {
        return this.a.b();
    }

    @Nullable
    public final InterstitialAdListener getListener() {
        return this.f6889b;
    }

    public final boolean isReadyToShow() {
        IronLog.API.info();
        return this.a.d();
    }

    public void onAdInstanceDidBecomeVisible() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdListener onInterstitialAdShown adInfo: " + getAdInfo());
        InterstitialAdListener interstitialAdListener = this.f6889b;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdShown(this);
        }
    }

    public void onAdInstanceDidClick() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdListener onInterstitialAdClicked adInfo: " + getAdInfo());
        InterstitialAdListener interstitialAdListener = this.f6889b;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdClicked(this);
        }
    }

    public void onAdInstanceDidDismiss() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdListener onInterstitialAdDismissed adInfo: " + getAdInfo());
        InterstitialAdListener interstitialAdListener = this.f6889b;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdDismissed(this);
        }
    }

    public void onAdInstanceDidFailedToShow(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdListener onInterstitialAdFailedToShow error : " + ironSourceError + " adInfo: " + getAdInfo());
        InterstitialAdListener interstitialAdListener = this.f6889b;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdFailedToShow(this, ironSourceError);
        }
    }

    public void onAdInstanceDidReward(@Nullable String str, int i) {
    }

    public void onAdInstanceDidShow() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdListener onInterstitialAdShown adInfo: " + getAdInfo());
        InterstitialAdListener interstitialAdListener = this.f6889b;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdShown(this);
        }
    }

    public final void setListener(@Nullable InterstitialAdListener interstitialAdListener) {
        this.f6889b = interstitialAdListener;
    }

    public final void show(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        IronLog.API.info();
        this.a.a(activity);
    }
}
