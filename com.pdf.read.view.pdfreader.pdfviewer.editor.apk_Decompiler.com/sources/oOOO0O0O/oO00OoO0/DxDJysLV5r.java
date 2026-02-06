package oOOO0O0O.oO00oOo0;

import android.view.MotionEvent;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.ui.AdActivity;
import oOOO0O0O.oO00oOo.C7529DxDJysLV5r;
import org.jetbrains.annotations.Nullable;

public final class DxDJysLV5r implements C7529DxDJysLV5r {
    final /* synthetic */ AdActivity this$0;

    public DxDJysLV5r(AdActivity adActivity) {
        this.this$0 = adActivity;
    }

    public boolean onTouch(@Nullable MotionEvent motionEvent) {
        MRAIDPresenter mraidPresenter$vungle_ads_release = this.this$0.getMraidPresenter$vungle_ads_release();
        if (mraidPresenter$vungle_ads_release == null) {
            return false;
        }
        mraidPresenter$vungle_ads_release.onViewTouched(motionEvent);
        return false;
    }
}
