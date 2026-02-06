package oOOO0O0O.o00ooOO;

import com.applovin.impl.l2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;

public final /* synthetic */ class OooOO0O implements Runnable {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ MaxNativeAdListener o0000OOO;
    public final /* synthetic */ MaxAd o0000OOo;

    public /* synthetic */ OooOO0O(boolean z, MaxNativeAdListener maxNativeAdListener, MaxAd maxAd, int i) {
        this.o0000OO0 = i;
        this.o0000OO = z;
        this.o0000OOO = maxNativeAdListener;
        this.o0000OOo = maxAd;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                l2.a(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            default:
                l2.b(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
