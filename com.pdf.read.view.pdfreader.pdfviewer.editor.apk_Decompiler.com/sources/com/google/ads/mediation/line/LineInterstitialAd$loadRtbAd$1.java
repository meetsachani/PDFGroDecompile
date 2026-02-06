package com.google.ads.mediation.line;

import com.five_corp.ad.AdLoader$LoadInterstitialAdCallback;
import com.five_corp.ad.FiveAdErrorCode;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import oOOO0O0O.o0OO0Ooo.OooO00o;
import oOOO0O0O.o0OO0o00.C3982OooO0o0;
import oOOO0O0O.o0OO0o00.SJowARcXwM;
import oOOO0O0O.o0OO0o00.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LineInterstitialAd$loadRtbAd$1 implements AdLoader$LoadInterstitialAdCallback {
    final /* synthetic */ LineInterstitialAd this$0;

    public LineInterstitialAd$loadRtbAd$1(LineInterstitialAd lineInterstitialAd) {
        this.this$0 = lineInterstitialAd;
    }

    public void onError(FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, "adErrorCode");
        this.this$0.mediationAdLoadCallback.onFailure(new AdError(fiveAdErrorCode.value, fiveAdErrorCode.name(), LineMediationAdapter.SDK_ERROR_DOMAIN));
    }

    public void onLoad(OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "fiveAdInterstitial");
        this.this$0.interstitialAd = oooO00o;
        if (this.this$0.networkExtras != null) {
            OooO00o access$getInterstitialAd$p = this.this$0.interstitialAd;
            if (access$getInterstitialAd$p != null) {
                access$getInterstitialAd$p.enableSound(this.this$0.networkExtras.getBoolean(LineExtras.KEY_ENABLE_AD_SOUND, true));
            } else {
                C8255OooO0o0.Ooooo00("interstitialAd");
                throw null;
            }
        }
        LineInterstitialAd lineInterstitialAd = this.this$0;
        lineInterstitialAd.mediationInterstitialAdCallback = (MediationInterstitialAdCallback) lineInterstitialAd.mediationAdLoadCallback.onSuccess(this.this$0);
        OooO00o access$getInterstitialAd$p2 = this.this$0.interstitialAd;
        if (access$getInterstitialAd$p2 != null) {
            LineInterstitialAd lineInterstitialAd2 = this.this$0;
            Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(lineInterstitialAd2, access$getInterstitialAd$p2, 1);
            C3982OooO0o0 oooO0o0 = access$getInterstitialAd$p2.o0000Oo0;
            oooO0o0.DxDJysLV5r.set(wja3o2vx62);
            oooO0o0.BsUTWEAMAI.set(new SJowARcXwM(lineInterstitialAd2, access$getInterstitialAd$p2, 0));
            return;
        }
        C8255OooO0o0.Ooooo00("interstitialAd");
        throw null;
    }
}
