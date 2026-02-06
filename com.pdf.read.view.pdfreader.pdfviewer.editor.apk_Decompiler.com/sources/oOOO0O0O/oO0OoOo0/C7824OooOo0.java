package oOOO0O0O.oO0OOOo0;

import android.view.View;
import com.vungle.ads.NativeAd;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOO0O.C7806OooO0oO;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOOo0.OooOo0  reason: case insensitive filesystem */
public final class C7824OooOo0 implements C7806OooO0oO {
    final /* synthetic */ NativeAd this$0;

    public C7824OooOo0(NativeAd nativeAd) {
        this.this$0 = nativeAd;
    }

    public void onImpression(@Nullable View view) {
        OooO.Companion.d("NativeAd", "ImpressionTracker checked the native ad view become visible.");
        NativeAdPresenter access$getPresenter$p = this.this$0.presenter;
        if (access$getPresenter$p != null) {
            NativeAdPresenter.processCommand$default(access$getPresenter$p, "videoViewed", (String) null, 2, (Object) null);
        }
        NativeAdPresenter access$getPresenter$p2 = this.this$0.presenter;
        if (access$getPresenter$p2 != null) {
            access$getPresenter$p2.processCommand("tpat", C7804OooO0Oo.CHECKPOINT_0);
        }
        NativeAdPresenter access$getPresenter$p3 = this.this$0.presenter;
        if (access$getPresenter$p3 != null) {
            access$getPresenter$p3.onImpression();
        }
        this.this$0.logViewVisibleOnPlay();
    }

    public void onViewInvisible(@Nullable View view) {
        if (!this.this$0.isInvisibleLogged.getAndSet(true)) {
            OooO.Companion.d("NativeAd", "ImpressionTracker checked the native ad view invisible on play.");
            SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(new C7843OoooO(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), this.this$0.getLogEntry$vungle_ads_release(), "1");
        }
    }
}
