package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.rewarded.RewardedAd;
import com.unity3d.ironsourceads.rewarded.RewardedAdLoaderListener;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class tr implements s0<RewardedAd> {
    @NotNull
    private final zv a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final RewardedAdLoaderListener f5261b;

    public tr(@NotNull zv zvVar, @NotNull RewardedAdLoaderListener rewardedAdLoaderListener) {
        C8255OooO0o0.OooOOO0(zvVar, "threadManager");
        C8255OooO0o0.OooOOO0(rewardedAdLoaderListener, "publisherListener");
        this.a = zvVar;
        this.f5261b = rewardedAdLoaderListener;
    }

    /* access modifiers changed from: private */
    public static final void a(tr trVar, IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(trVar, "this$0");
        C8255OooO0o0.OooOOO0(ironSourceError, "$error");
        trVar.f5261b.onRewardedAdLoadFailed(ironSourceError);
    }

    public void onAdLoadFailed(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdLoaderListener.onRewardedAdLoadFailed error: " + ironSourceError);
        this.a.a(new C6585OooO0o0(17, this, ironSourceError));
    }

    public void a(@NotNull RewardedAd rewardedAd) {
        C8255OooO0o0.OooOOO0(rewardedAd, "adObject");
        this.a.a(new C6585OooO0o0(16, rewardedAd, this));
    }

    /* access modifiers changed from: private */
    public static final void a(RewardedAd rewardedAd, tr trVar) {
        C8255OooO0o0.OooOOO0(rewardedAd, "$adObject");
        C8255OooO0o0.OooOOO0(trVar, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdLoaderListener.onRewardedAdLoaded adInfo: " + rewardedAd.getAdInfo());
        trVar.f5261b.onRewardedAdLoaded(rewardedAd);
    }
}
