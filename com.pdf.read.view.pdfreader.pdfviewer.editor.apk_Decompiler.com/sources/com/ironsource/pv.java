package com.ironsource;

import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class pv implements LevelPlayRewardedAdListener {
    public void onAdClicked(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        fr.a().a(new Placement(0, levelPlayAdInfo.getPlacementName(), false, "", 0, (nq) null), vv.a.a(levelPlayAdInfo));
    }

    public void onAdClosed(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        fr.a().b(vv.a.a(levelPlayAdInfo));
    }

    public void onAdDisplayFailed(@NotNull LevelPlayAdError levelPlayAdError, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        fr a = fr.a();
        vv vvVar = vv.a;
        a.a(vvVar.a(levelPlayAdError), vvVar.a(levelPlayAdInfo));
    }

    public void onAdDisplayed(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        fr.a().c(vv.a.a(levelPlayAdInfo));
    }

    public void onAdLoadFailed(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        fr.a().a(vv.a.a(levelPlayAdError));
    }

    public void onAdLoaded(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        fr.a().d(vv.a.a(levelPlayAdInfo));
    }

    public void onAdRewarded(@NotNull LevelPlayReward levelPlayReward, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayReward, s.j);
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        fr.a().b(new Placement(0, levelPlayAdInfo.getPlacementName(), false, levelPlayReward.getName(), levelPlayReward.getAmount(), (nq) null), vv.a.a(levelPlayAdInfo));
    }
}
