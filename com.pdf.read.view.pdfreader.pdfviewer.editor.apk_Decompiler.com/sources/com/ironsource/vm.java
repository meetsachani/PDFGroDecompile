package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class vm {

    public static final class a implements im {
        final /* synthetic */ LevelPlayRewardedAdListener a;

        public a(LevelPlayRewardedAdListener levelPlayRewardedAdListener) {
            this.a = levelPlayRewardedAdListener;
        }

        public void onAdClicked(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdClicked() adInfo: " + levelPlayAdInfo);
            this.a.onAdClicked(levelPlayAdInfo);
        }

        public void onAdClosed(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdClosed() adInfo: " + levelPlayAdInfo);
            this.a.onAdClosed(levelPlayAdInfo);
        }

        public void onAdDisplayFailed(@NotNull LevelPlayAdError levelPlayAdError, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdDisplayFailed() adInfo: " + levelPlayAdInfo + " error: " + levelPlayAdError);
            this.a.onAdDisplayFailed(levelPlayAdError, levelPlayAdInfo);
        }

        public void onAdDisplayed(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdDisplayed() adInfo: " + levelPlayAdInfo);
            this.a.onAdDisplayed(levelPlayAdInfo);
        }

        public void onAdInfoChanged(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdInfoChanged() adInfo: " + levelPlayAdInfo);
            this.a.onAdInfoChanged(levelPlayAdInfo);
        }

        public void onAdLoadFailed(@NotNull LevelPlayAdError levelPlayAdError) {
            C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdLoadFailed() error: " + levelPlayAdError);
            this.a.onAdLoadFailed(levelPlayAdError);
        }

        public void onAdLoaded(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdLoaded() adInfo: " + levelPlayAdInfo);
            this.a.onAdLoaded(levelPlayAdInfo);
        }

        public void onAdRewarded(@NotNull LevelPlayReward levelPlayReward, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayReward, s.j);
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdRewarded() reward: " + levelPlayReward + " adInfo: " + levelPlayAdInfo);
            this.a.onAdRewarded(levelPlayReward, levelPlayAdInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final im b(LevelPlayRewardedAdListener levelPlayRewardedAdListener) {
        return new a(levelPlayRewardedAdListener);
    }
}
