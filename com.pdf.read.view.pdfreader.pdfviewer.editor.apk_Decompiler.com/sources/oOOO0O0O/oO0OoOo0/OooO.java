package oOOO0O0O.oO0OOOo0;

import android.content.Context;
import com.ironsource.d9;
import com.vungle.ads.BaseAd;
import com.vungle.ads.BaseFullscreenAd$play$2;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oOOo.C7524SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class OooO extends BaseAd implements OooOOO0 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO(@NotNull Context context, @NotNull String str, @NotNull eyd3OXAZgV eyd3oxazgv) {
        super(context, str, eyd3oxazgv);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adConfig");
    }

    public void load(@Nullable String str) {
        setSignaledAd$vungle_ads_release(getSignalManager$vungle_ads_release().getSignaledAd(getPlacementId()));
        super.load(str);
    }

    public void onAdLoaded$vungle_ads_release(@NotNull C7449OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        super.onAdLoaded$vungle_ads_release(oooOo0);
        C7524SJowARcXwM signaledAd$vungle_ads_release = getSignaledAd$vungle_ads_release();
        if (signaledAd$vungle_ads_release != null) {
            signaledAd$vungle_ads_release.setAdAvailabilityCallbackTime(System.currentTimeMillis());
        }
    }

    public void play(@Nullable Context context) {
        SJowARcXwM sJowARcXwM = SJowARcXwM.INSTANCE;
        SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, new C7843OoooO(Sdk$SDKMetric.SDKMetricType.PLAY_AD_API), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        getResponseToShowMetric$vungle_ads_release().markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, getResponseToShowMetric$vungle_ads_release(), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        getShowToFailMetric$vungle_ads_release().markStart();
        getShowToCloseMetric$vungle_ads_release().markStart();
        C7524SJowARcXwM signaledAd$vungle_ads_release = getSignaledAd$vungle_ads_release();
        if (signaledAd$vungle_ads_release != null) {
            signaledAd$vungle_ads_release.setPlayAdTime(System.currentTimeMillis());
            signaledAd$vungle_ads_release.calculateTimeBetweenAdAvailabilityAndPlayAd();
            getSignalManager$vungle_ads_release().registerSignaledAd(context, signaledAd$vungle_ads_release);
        }
        getAdInternal$vungle_ads_release().play(context, new BaseFullscreenAd$play$2(this));
    }
}
