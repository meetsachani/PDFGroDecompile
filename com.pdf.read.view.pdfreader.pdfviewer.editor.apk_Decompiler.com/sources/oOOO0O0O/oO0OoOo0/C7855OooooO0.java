package oOOO0O0O.oO0OOOo0;

import android.view.MotionEvent;
import com.vungle.ads.VungleBannerView;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import oOOO0O0O.oO00oOo.C7529DxDJysLV5r;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOOo0.OooooO0  reason: case insensitive filesystem */
public final class C7855OooooO0 implements C7529DxDJysLV5r {
    final /* synthetic */ VungleBannerView this$0;

    public C7855OooooO0(VungleBannerView vungleBannerView) {
        this.this$0 = vungleBannerView;
    }

    public boolean onTouch(@Nullable MotionEvent motionEvent) {
        MRAIDPresenter access$getPresenter$p = this.this$0.presenter;
        if (access$getPresenter$p == null) {
            return false;
        }
        access$getPresenter$p.onViewTouched(motionEvent);
        return false;
    }
}
