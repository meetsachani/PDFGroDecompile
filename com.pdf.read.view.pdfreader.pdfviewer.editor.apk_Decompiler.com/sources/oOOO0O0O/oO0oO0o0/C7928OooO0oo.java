package oOOO0O0O.oO0Oo0o0;

import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0Oo0o0.OooO0oo  reason: case insensitive filesystem */
public final class C7928OooO0oo implements C7781OooO, DxDJysLV5r {
    public Wja3o2vx62 o0000OO;
    public final eyd3OXAZgV o0000OO0;

    public C7928OooO0oo(eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = eyd3oxazgv;
    }

    public final void cancel() {
        this.o0000OO.dispose();
    }

    public final void onComplete() {
        this.o0000OO0.onComplete();
    }

    public final void onError(Throwable th) {
        this.o0000OO0.onError(th);
    }

    public final void onNext(Object obj) {
        this.o0000OO0.onNext(obj);
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.o0000OO = wja3o2vx62;
        this.o0000OO0.onSubscribe(this);
    }

    public final void request(long j) {
    }
}
