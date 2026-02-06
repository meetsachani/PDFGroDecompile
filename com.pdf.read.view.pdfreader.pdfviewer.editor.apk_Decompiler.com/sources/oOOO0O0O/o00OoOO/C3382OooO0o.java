package oOOO0O0O.o00ooOO;

import com.applovin.impl.l2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;

/* renamed from: oOOO0O0O.o00ooOO.OooO0o  reason: case insensitive filesystem */
public final /* synthetic */ class C3382OooO0o implements Runnable {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ MaxAdListener o0000OOO;
    public final /* synthetic */ MaxAd o0000OOo;

    public /* synthetic */ C3382OooO0o(boolean z, MaxAdListener maxAdListener, MaxAd maxAd, int i) {
        this.o0000OO0 = i;
        this.o0000OO = z;
        this.o0000OOO = maxAdListener;
        this.o0000OOo = maxAd;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                l2.c(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            case 1:
                l2.a(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            case 2:
                l2.d(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            case 3:
                l2.b(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            case 4:
                l2.e(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            default:
                l2.f(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
