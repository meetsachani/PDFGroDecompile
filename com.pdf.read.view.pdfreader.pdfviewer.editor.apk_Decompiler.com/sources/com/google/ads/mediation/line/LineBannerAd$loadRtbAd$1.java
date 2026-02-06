package com.google.ads.mediation.line;

import com.five_corp.ad.AdLoader$LoadBannerAdCallback;
import com.five_corp.ad.FiveAdErrorCode;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import oOOO0O0O.o0OO0Ooo.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LineBannerAd$loadRtbAd$1 implements AdLoader$LoadBannerAdCallback {
    final /* synthetic */ LineBannerAd this$0;

    public LineBannerAd$loadRtbAd$1(LineBannerAd lineBannerAd) {
        this.this$0 = lineBannerAd;
    }

    public void onError(FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, "adErrorCode");
        this.this$0.mediationAdLoadCallback.onFailure(new AdError(fiveAdErrorCode.value, fiveAdErrorCode.name(), LineMediationAdapter.SDK_ERROR_DOMAIN));
    }

    public void onLoad(OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fiveAdCustomLayout");
        this.this$0.adView = oyIbF7L6XB;
        if (this.this$0.networkExtras != null) {
            OyIbF7L6XB access$getAdView$p = this.this$0.adView;
            if (access$getAdView$p != null) {
                access$getAdView$p.enableSound(this.this$0.networkExtras.getBoolean(LineExtras.KEY_ENABLE_AD_SOUND, false));
            } else {
                C8255OooO0o0.Ooooo00("adView");
                throw null;
            }
        }
        OyIbF7L6XB access$getAdView$p2 = this.this$0.adView;
        if (access$getAdView$p2 != null) {
            access$getAdView$p2.setEventListener(this.this$0);
            LineBannerAd lineBannerAd = this.this$0;
            lineBannerAd.mediationBannerAdCallback = (MediationBannerAdCallback) lineBannerAd.mediationAdLoadCallback.onSuccess(this.this$0);
            return;
        }
        C8255OooO0o0.Ooooo00("adView");
        throw null;
    }
}
