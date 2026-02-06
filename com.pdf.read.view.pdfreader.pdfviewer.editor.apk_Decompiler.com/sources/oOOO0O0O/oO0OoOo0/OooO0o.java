package oOOO0O0O.oO0OOOo0;

import android.view.View;
import com.vungle.ads.BannerView;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOO0O.C7806OooO0oO;
import org.jetbrains.annotations.Nullable;

public final class OooO0o implements C7806OooO0oO {
    final /* synthetic */ BannerView this$0;

    public OooO0o(BannerView bannerView) {
        this.this$0 = bannerView;
    }

    public void onImpression(@Nullable View view) {
        OooO.Companion.d("BannerView", "ImpressionTracker checked the banner view become visible.");
        this.this$0.isOnImpressionCalled = true;
        this.this$0.logViewVisibleOnPlay();
        this.this$0.checkHardwareAcceleration();
        MRAIDPresenter access$getPresenter$p = this.this$0.presenter;
        if (access$getPresenter$p != null) {
            access$getPresenter$p.start();
        }
    }

    public void onViewInvisible(@Nullable View view) {
        if (!this.this$0.isInvisibleLogged.getAndSet(true)) {
            OooO.Companion.d("BannerView", "ImpressionTracker checked the banner view invisible on play.");
            SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(new C7843OoooO(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), this.this$0.getAdvertisement().getLogEntry$vungle_ads_release(), "1");
        }
    }
}
