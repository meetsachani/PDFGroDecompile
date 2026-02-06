package com.google.ads.mediation.moloco;

import com.google.android.gms.ads.AdError;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.MolocoAdError;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class MolocoBannerAd$loadAd$createBannerCallback$1 implements Function2<Banner, MolocoAdError.AdCreateError, Unit> {
    final /* synthetic */ MolocoBannerAd this$0;

    public MolocoBannerAd$loadAd$createBannerCallback$1(MolocoBannerAd molocoBannerAd) {
        this.this$0 = molocoBannerAd;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Banner) obj, (MolocoAdError.AdCreateError) obj2);
        return Unit.INSTANCE;
    }

    public void invoke(Banner banner, MolocoAdError.AdCreateError adCreateError) {
        if (adCreateError != null) {
            this.this$0.mediationAdLoadCallback.onFailure(new AdError(adCreateError.getErrorCode(), adCreateError.getDescription(), "com.moloco.sdk"));
        } else if (banner == null) {
            this.this$0.mediationAdLoadCallback.onFailure(new AdError(103, MolocoMediationAdapter.ERROR_MSG_AD_IS_NULL, "com.google.ads.mediation.moloco"));
        } else {
            this.this$0.molocoAd = banner;
            Banner access$getMolocoAd$p = this.this$0.molocoAd;
            if (access$getMolocoAd$p != null) {
                access$getMolocoAd$p.setAdShowListener(this.this$0);
                Banner access$getMolocoAd$p2 = this.this$0.molocoAd;
                if (access$getMolocoAd$p2 != null) {
                    access$getMolocoAd$p2.load(this.this$0.bidResponse, this.this$0);
                } else {
                    C8255OooO0o0.Ooooo00("molocoAd");
                    throw null;
                }
            } else {
                C8255OooO0o0.Ooooo00("molocoAd");
                throw null;
            }
        }
    }
}
