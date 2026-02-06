package oOOO0O0O.oO00oOo0;

import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.ui.AdActivity;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.o0000OOO;
import oOOO0O0O.oO00oOo.C7530HISPj7KHQ7;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;

/* renamed from: oOOO0O0O.oO00oOo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7540eyd3OXAZgV implements C7530HISPj7KHQ7 {
    final /* synthetic */ C8218SJowARcXwM $signalManager$delegate;
    final /* synthetic */ AdActivity this$0;

    public C7540eyd3OXAZgV(AdActivity adActivity, C8218SJowARcXwM sJowARcXwM) {
        this.this$0 = adActivity;
        this.$signalManager$delegate = sJowARcXwM;
    }

    public void close() {
        MRAIDPresenter mraidPresenter$vungle_ads_release = this.this$0.getMraidPresenter$vungle_ads_release();
        C7753OooO0oO oooO0oO = null;
        Long viewStatus = mraidPresenter$vungle_ads_release != null ? mraidPresenter$vungle_ads_release.getViewStatus() : null;
        if (viewStatus != null) {
            long longValue = viewStatus.longValue();
            SJowARcXwM sJowARcXwM = SJowARcXwM.INSTANCE;
            Sdk$SDKMetric.SDKMetricType sDKMetricType = Sdk$SDKMetric.SDKMetricType.AD_CLOSED_BEFORE_IMPRESSION;
            C7449OooOo0 advertisement$vungle_ads_release = AdActivity.Companion.getAdvertisement$vungle_ads_release();
            if (advertisement$vungle_ads_release != null) {
                oooO0oO = advertisement$vungle_ads_release.getLogEntry$vungle_ads_release();
            }
            SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, sDKMetricType, longValue, oooO0oO, (String) null, 8, (Object) null);
        }
        o0000OOO access$getUnclosedAd$p = this.this$0.unclosedAd;
        if (access$getUnclosedAd$p != null) {
            AdActivity.m4385onCreate$lambda0(this.$signalManager$delegate).removeUnclosedAd(access$getUnclosedAd$p);
        }
        this.this$0.finish();
    }
}
