package oOOO0O0O.oO00oOo0;

import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.ui.AdActivity;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.Wja3o2vx62;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;

/* renamed from: oOOO0O0O.oO00oOo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7539Wja3o2vx62 extends Wja3o2vx62 {
    final /* synthetic */ AdActivity this$0;

    public C7539Wja3o2vx62(AdActivity adActivity) {
        this.this$0 = adActivity;
    }

    public void onBackground() {
        MRAIDPresenter mraidPresenter$vungle_ads_release = this.this$0.getMraidPresenter$vungle_ads_release();
        C7753OooO0oO oooO0oO = null;
        Long viewStatus = mraidPresenter$vungle_ads_release != null ? mraidPresenter$vungle_ads_release.getViewStatus() : null;
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.d("AdActivity", "App is in background, status: " + viewStatus);
        if (viewStatus != null) {
            long longValue = viewStatus.longValue();
            SJowARcXwM sJowARcXwM = SJowARcXwM.INSTANCE;
            Sdk$SDKMetric.SDKMetricType sDKMetricType = Sdk$SDKMetric.SDKMetricType.AD_BACKGROUND_BEFORE_IMPRESSION;
            C7449OooOo0 advertisement$vungle_ads_release = AdActivity.Companion.getAdvertisement$vungle_ads_release();
            if (advertisement$vungle_ads_release != null) {
                oooO0oO = advertisement$vungle_ads_release.getLogEntry$vungle_ads_release();
            }
            SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, sDKMetricType, longValue, oooO0oO, (String) null, 8, (Object) null);
        }
    }

    public void onForeground() {
    }
}
