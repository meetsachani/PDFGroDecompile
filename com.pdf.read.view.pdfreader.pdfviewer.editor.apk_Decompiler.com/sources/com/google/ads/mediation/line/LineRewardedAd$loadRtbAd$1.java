package com.google.ads.mediation.line;

import com.five_corp.ad.AdLoader$LoadRewardAdCallback;
import com.five_corp.ad.FiveAdErrorCode;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import oOOO0O0O.o0OO0Ooo.C3966OooO0Oo;
import oOOO0O0O.o0OO0o00.C3982OooO0o0;
import oOOO0O0O.o0OO0o00.SJowARcXwM;
import oOOO0O0O.o0OO0o00.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LineRewardedAd$loadRtbAd$1 implements AdLoader$LoadRewardAdCallback {
    final /* synthetic */ LineRewardedAd this$0;

    public LineRewardedAd$loadRtbAd$1(LineRewardedAd lineRewardedAd) {
        this.this$0 = lineRewardedAd;
    }

    public void onError(FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, "adErrorCode");
        this.this$0.mediationAdLoadCallback.onFailure(new AdError(fiveAdErrorCode.value, fiveAdErrorCode.name(), LineMediationAdapter.SDK_ERROR_DOMAIN));
    }

    public void onLoad(C3966OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "fiveAdRewarded");
        this.this$0.rewardedAd = oooO0Oo;
        if (this.this$0.networkExtras != null) {
            C3966OooO0Oo access$getRewardedAd$p = this.this$0.rewardedAd;
            if (access$getRewardedAd$p != null) {
                access$getRewardedAd$p.enableSound(this.this$0.networkExtras.getBoolean(LineExtras.KEY_ENABLE_AD_SOUND, true));
            } else {
                C8255OooO0o0.Ooooo00("rewardedAd");
                throw null;
            }
        }
        LineRewardedAd lineRewardedAd = this.this$0;
        lineRewardedAd.mediationRewardedAdCallback = (MediationRewardedAdCallback) lineRewardedAd.mediationAdLoadCallback.onSuccess(this.this$0);
        C3966OooO0Oo access$getRewardedAd$p2 = this.this$0.rewardedAd;
        if (access$getRewardedAd$p2 != null) {
            LineRewardedAd lineRewardedAd2 = this.this$0;
            Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(lineRewardedAd2, access$getRewardedAd$p2, 2);
            C3982OooO0o0 oooO0o0 = access$getRewardedAd$p2.o0000Oo0;
            oooO0o0.DxDJysLV5r.set(wja3o2vx62);
            oooO0o0.BsUTWEAMAI.set(new SJowARcXwM(lineRewardedAd2, access$getRewardedAd$p2, 1));
            return;
        }
        C8255OooO0o0.Ooooo00("rewardedAd");
        throw null;
    }
}
