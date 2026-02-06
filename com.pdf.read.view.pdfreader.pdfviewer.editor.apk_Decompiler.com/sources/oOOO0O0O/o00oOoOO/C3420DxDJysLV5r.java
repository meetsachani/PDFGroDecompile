package oOOO0O0O.o00ooOoO;

import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.mediation.MaxAd;

/* renamed from: oOOO0O0O.o00ooOoO.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C3420DxDJysLV5r implements Runnable {
    public final /* synthetic */ MaxFullscreenAdImpl.b o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ MaxAd o0000OOO;

    public /* synthetic */ C3420DxDJysLV5r(MaxFullscreenAdImpl.b bVar, MaxAd maxAd, int i) {
        this.o0000OO0 = i;
        this.o0000OO = bVar;
        this.o0000OOO = maxAd;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.a(this.o0000OOO);
                return;
            default:
                this.o0000OO.b(this.o0000OOO);
                return;
        }
    }
}
