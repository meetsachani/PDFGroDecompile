package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class lm {

    public static final class a implements im {
        final /* synthetic */ LevelPlayInterstitialAdListener a;

        public a(LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
            this.a = levelPlayInterstitialAdListener;
        }

        public void onAdClicked(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdClicked() adInfo: " + levelPlayAdInfo);
            this.a.onAdClicked(levelPlayAdInfo);
        }

        public void onAdClosed(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdClosed() adInfo: " + levelPlayAdInfo);
            this.a.onAdClosed(levelPlayAdInfo);
        }

        public void onAdDisplayFailed(@NotNull LevelPlayAdError levelPlayAdError, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdDisplayFailed() adInfo: " + levelPlayAdInfo + " error: " + levelPlayAdError);
            this.a.onAdDisplayFailed(levelPlayAdError, levelPlayAdInfo);
        }

        public void onAdDisplayed(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdDisplayed() adInfo: " + levelPlayAdInfo);
            this.a.onAdDisplayed(levelPlayAdInfo);
        }

        public void onAdInfoChanged(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdInfoChanged() adInfo: " + levelPlayAdInfo);
            this.a.onAdInfoChanged(levelPlayAdInfo);
        }

        public void onAdLoadFailed(@NotNull LevelPlayAdError levelPlayAdError) {
            C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdLoaded() error: " + levelPlayAdError);
            this.a.onAdLoadFailed(levelPlayAdError);
        }

        public void onAdLoaded(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
            C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdLoaded() adInfo: " + levelPlayAdInfo);
            this.a.onAdLoaded(levelPlayAdInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final im b(LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
        return new a(levelPlayInterstitialAdListener);
    }
}
