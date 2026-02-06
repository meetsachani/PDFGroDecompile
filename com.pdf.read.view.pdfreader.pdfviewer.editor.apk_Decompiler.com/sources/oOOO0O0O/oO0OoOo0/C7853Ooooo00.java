package oOOO0O0O.oO0OOOo0;

import android.view.View;
import com.vungle.ads.VungleBannerView;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOO0O.C7806OooO0oO;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOOo0.Ooooo00  reason: case insensitive filesystem */
public final class C7853Ooooo00 implements C7806OooO0oO {
    final /* synthetic */ VungleBannerView this$0;

    public C7853Ooooo00(VungleBannerView vungleBannerView) {
        this.this$0 = vungleBannerView;
    }

    public void onImpression(@Nullable View view) {
        OooO.Companion.d("VungleBannerView", "ImpressionTracker checked the banner view become visible.");
        this.this$0.isOnImpressionCalled = true;
        this.this$0.logViewVisibleOnPlay();
        this.this$0.checkHardwareAcceleration();
        MRAIDPresenter access$getPresenter$p = this.this$0.presenter;
        if (access$getPresenter$p != null) {
            access$getPresenter$p.start();
        }
    }

    public void onViewInvisible(@Nullable View view) {
        this.this$0.logViewInvisibleOnPlay();
    }
}
