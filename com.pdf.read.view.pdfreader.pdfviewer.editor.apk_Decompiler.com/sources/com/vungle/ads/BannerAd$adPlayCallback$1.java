package com.vungle.ads;

import oOOO0O0O.oO00oO0o.C7513eyd3OXAZgV;
import oOOO0O0O.oO0OO00O.C7756OooOOOo;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BannerAd$adPlayCallback$1 implements C7513eyd3OXAZgV {
    final /* synthetic */ BannerAd this$0;

    public BannerAd$adPlayCallback$1(BannerAd bannerAd) {
        this.this$0 = bannerAd;
    }

    public void onAdClick(@Nullable String str) {
        C7756OooOOOo.INSTANCE.runOnUiThread(new BannerAd$adPlayCallback$1$onAdClick$1(this.this$0));
        this.this$0.getDisplayToClickMetric$vungle_ads_release().markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.this$0.getDisplayToClickMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
    }

    public void onAdEnd(@Nullable String str) {
        C7756OooOOOo.INSTANCE.runOnUiThread(new BannerAd$adPlayCallback$1$onAdEnd$1(this.this$0));
    }

    public void onAdImpression(@Nullable String str) {
        C7756OooOOOo.INSTANCE.runOnUiThread(new BannerAd$adPlayCallback$1$onAdImpression$1(this.this$0));
        this.this$0.getPresentToDisplayMetric$vungle_ads_release().markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.this$0.getPresentToDisplayMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        this.this$0.getDisplayToClickMetric$vungle_ads_release().markStart();
    }

    public void onAdLeftApplication(@Nullable String str) {
        C7756OooOOOo.INSTANCE.runOnUiThread(new BannerAd$adPlayCallback$1$onAdLeftApplication$1(this.this$0));
    }

    public void onAdRewarded(@Nullable String str) {
    }

    public void onAdStart(@Nullable String str) {
        this.this$0.getSignalManager$vungle_ads_release().increaseSessionDepthCounter();
        this.this$0.getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release().markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.this$0.getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        this.this$0.getPresentToDisplayMetric$vungle_ads_release().markStart();
        C7756OooOOOo.INSTANCE.runOnUiThread(new BannerAd$adPlayCallback$1$onAdStart$1(this.this$0));
    }

    public void onFailure(@NotNull VungleError vungleError) {
        C8255OooO0o0.OooOOO0(vungleError, "error");
        this.this$0.getShowToFailMetric$vungle_ads_release().markEnd();
        SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(this.this$0.getShowToFailMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), String.valueOf(vungleError.getCode()));
        C7756OooOOOo.INSTANCE.runOnUiThread(new BannerAd$adPlayCallback$1$onFailure$1(this.this$0, vungleError));
    }
}
