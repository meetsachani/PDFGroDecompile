package oOOO0O0O.oO0Oo0O;

import io.reactivex.exceptions.CompositeException;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Oo0O.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7902DxDJysLV5r implements C7801Wja3o2vx62 {
    private final C7801Wja3o2vx62 downstream;
    public final /* synthetic */ C7901BsUTWEAMAI o0000OO0;

    public C7902DxDJysLV5r(C7901BsUTWEAMAI bsUTWEAMAI, C7801Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = bsUTWEAMAI;
        this.downstream = wja3o2vx62;
    }

    public final void onComplete() {
        this.downstream.onComplete();
    }

    public final void onError(Throwable th) {
        try {
            if (this.o0000OO0.o0000OO.test(th)) {
                this.downstream.onComplete();
            } else {
                this.downstream.onError(th);
            }
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.downstream.onSubscribe(wja3o2vx62);
    }
}
