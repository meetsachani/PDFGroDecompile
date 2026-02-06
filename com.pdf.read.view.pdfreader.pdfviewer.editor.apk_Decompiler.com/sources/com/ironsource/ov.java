package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ov implements LevelPlayInterstitialAdListener {
    public void onAdClicked(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        ah.a().b(vv.a.a(levelPlayAdInfo));
    }

    public void onAdClosed(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        ah.a().c(vv.a.a(levelPlayAdInfo));
    }

    public void onAdDisplayFailed(@NotNull LevelPlayAdError levelPlayAdError, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        ah a = ah.a();
        vv vvVar = vv.a;
        a.a(vvVar.a(levelPlayAdError), vvVar.a(levelPlayAdInfo));
    }

    public void onAdDisplayed(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        ah.a().f(vv.a.a(levelPlayAdInfo));
    }

    public void onAdLoadFailed(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        ah.a().a(vv.a.a(levelPlayAdError));
    }

    public void onAdLoaded(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        ah.a().e(vv.a.a(levelPlayAdInfo));
    }
}
