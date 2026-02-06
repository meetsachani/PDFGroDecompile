package oOOO0O0O.oO0OOOo0;

import android.view.View;
import com.vungle.ads.NativeAd;

/* renamed from: oOOO0O0O.oO0OOOo0.OooOOoo  reason: case insensitive filesystem */
public final /* synthetic */ class C7823OooOOoo implements View.OnClickListener {
    public final /* synthetic */ NativeAd o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7823OooOOoo(NativeAd nativeAd, int i) {
        this.o0000OO0 = i;
        this.o0000OO = nativeAd;
    }

    public final void onClick(View view) {
        switch (this.o0000OO0) {
            case 0:
                NativeAd.m4325registerViewForInteraction$lambda2(this.o0000OO, view);
                return;
            default:
                NativeAd.m4326registerViewForInteraction$lambda4$lambda3(this.o0000OO, view);
                return;
        }
    }
}
