package oOOO0O0O.oO0OOOo0;

import android.view.MotionEvent;
import com.vungle.ads.BannerView;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import oOOO0O0O.oO00oOo.C7529DxDJysLV5r;
import org.jetbrains.annotations.Nullable;

public final class OooO0OO implements C7529DxDJysLV5r {
    final /* synthetic */ BannerView this$0;

    public OooO0OO(BannerView bannerView) {
        this.this$0 = bannerView;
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
