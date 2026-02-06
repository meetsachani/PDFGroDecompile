package oOOO0O0O.o0OOOo0o;

import android.view.View;
import com.google.ads.mediation.moloco.MolocoNativeAd;

public final /* synthetic */ class eyd3OXAZgV implements View.OnClickListener {
    public final /* synthetic */ MolocoNativeAd o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ eyd3OXAZgV(MolocoNativeAd molocoNativeAd, int i) {
        this.o0000OO0 = i;
        this.o0000OO = molocoNativeAd;
    }

    public final void onClick(View view) {
        switch (this.o0000OO0) {
            case 0:
                MolocoNativeAd.trackViews$lambda$11(this.o0000OO, view);
                return;
            default:
                MolocoNativeAd.trackViews$lambda$13$lambda$12(this.o0000OO, view);
                return;
        }
    }
}
