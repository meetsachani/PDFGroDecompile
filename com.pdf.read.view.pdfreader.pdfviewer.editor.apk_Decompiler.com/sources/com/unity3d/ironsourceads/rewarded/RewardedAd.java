package com.unity3d.ironsourceads.rewarded;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.pr;
import com.ironsource.qr;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RewardedAd implements qr {
    @NotNull
    private final pr a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private RewardedAdListener f6893b;

    public RewardedAd(@NotNull pr prVar) {
        C8255OooO0o0.OooOOO0(prVar, "rewardedAdInternal");
        this.a = prVar;
        prVar.a((qr) this);
    }

    @NotNull
    public final RewardedAdInfo getAdInfo() {
        return this.a.b();
    }

    @Nullable
    public final RewardedAdListener getListener() {
        return this.f6893b;
    }

    public final boolean isReadyToShow() {
        IronLog.API.info();
        return this.a.d();
    }

    public void onAdInstanceDidBecomeVisible() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onRewardedAdShown adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f6893b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdShown(this);
        }
    }

    public void onRewardedAdClicked() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onRewardedAdClicked adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f6893b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdClicked(this);
        }
    }

    public void onRewardedAdDismissed() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onRewardedAdDismissed adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f6893b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdDismissed(this);
        }
    }

    public void onRewardedAdFailedToShow(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onRewardedAdFailedToShow error: " + ironSourceError + " adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f6893b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdFailedToShow(this, ironSourceError);
        }
    }

    public void onRewardedAdShown() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onRewardedAdShown adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f6893b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdShown(this);
        }
    }

    public void onUserEarnedReward() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onUserEarnedReward adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f6893b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onUserEarnedReward(this);
        }
    }

    public final void setListener(@Nullable RewardedAdListener rewardedAdListener) {
        this.f6893b = rewardedAdListener;
    }

    public final void show(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        IronLog.API.info();
        this.a.a(activity);
    }
}
