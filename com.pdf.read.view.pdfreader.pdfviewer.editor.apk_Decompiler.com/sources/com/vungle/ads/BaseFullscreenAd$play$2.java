package com.vungle.ads;

import oOOO0O0O.oO00oO0o.C7513eyd3OXAZgV;
import oOOO0O0O.oO0OO00O.C7756OooOOOo;
import oOOO0O0O.oO0OOOo0.OooO;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BaseFullscreenAd$play$2 implements C7513eyd3OXAZgV {
    final /* synthetic */ OooO this$0;

    public BaseFullscreenAd$play$2(OooO oooO) {
        this.this$0 = oooO;
    }

    public void onAdClick(@Nullable String str) {
        C7756OooOOOo.INSTANCE.runOnUiThread(new BaseFullscreenAd$play$2$onAdClick$1(this.this$0));
        this.this$0.getDisplayToClickMetric$vungle_ads_release().markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.this$0.getDisplayToClickMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
    }

    public void onAdEnd(@Nullable String str) {
        C7756OooOOOo.INSTANCE.runOnUiThread(new BaseFullscreenAd$play$2$onAdEnd$1(this.this$0));
        this.this$0.getShowToCloseMetric$vungle_ads_release().markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.this$0.getShowToCloseMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
    }

    public void onAdImpression(@Nullable String str) {
        C7756OooOOOo.INSTANCE.runOnUiThread(new BaseFullscreenAd$play$2$onAdImpression$1(this.this$0));
        this.this$0.getPresentToDisplayMetric$vungle_ads_release().markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.this$0.getPresentToDisplayMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        this.this$0.getDisplayToClickMetric$vungle_ads_release().markStart();
    }

    public void onAdLeftApplication(@Nullable String str) {
        C7756OooOOOo.INSTANCE.runOnUiThread(new BaseFullscreenAd$play$2$onAdLeftApplication$1(this.this$0));
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.this$0.getLeaveApplicationMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
    }

    public void onAdRewarded(@Nullable String str) {
        C7756OooOOOo.INSTANCE.runOnUiThread(new BaseFullscreenAd$play$2$onAdRewarded$1(this.this$0));
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.this$0.getRewardedMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
    }

    public void onAdStart(@Nullable String str) {
        this.this$0.getSignalManager$vungle_ads_release().increaseSessionDepthCounter();
        this.this$0.getPresentToDisplayMetric$vungle_ads_release().markStart();
        C7756OooOOOo.INSTANCE.runOnUiThread(new BaseFullscreenAd$play$2$onAdStart$1(this.this$0));
    }

    public void onFailure(@NotNull VungleError vungleError) {
        C8255OooO0o0.OooOOO0(vungleError, "error");
        C7756OooOOOo.INSTANCE.runOnUiThread(new BaseFullscreenAd$play$2$onFailure$1(this.this$0, vungleError));
        this.this$0.getShowToFailMetric$vungle_ads_release().markEnd();
        SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(this.this$0.getShowToFailMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), String.valueOf(vungleError.getCode()));
    }
}
