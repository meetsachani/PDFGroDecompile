package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.banner.LevelPlayBannerAdViewListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class nv implements LevelPlayBannerAdViewListener {
    public void onAdClicked(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        t5.a().b(vv.a.a(levelPlayAdInfo));
    }

    public void onAdDisplayed(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        t5.a().f(vv.a.a(levelPlayAdInfo));
    }

    public void onAdLeftApplication(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        t5.a().c(vv.a.a(levelPlayAdInfo));
    }

    public void onAdLoadFailed(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        t5.a().a(vv.a.a(levelPlayAdError));
    }

    public void onAdLoaded(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        t5.a().d(vv.a.a(levelPlayAdInfo));
    }
}
