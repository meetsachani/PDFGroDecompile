package oOOO0O0O.oO0OoO0;

import io.reactivex.internal.disposables.SequentialDisposable;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OoO0.OooO0o0  reason: case insensitive filesystem */
public final class C7950OooO0o0 implements C7781OooO {
    public final C7789OooO0oo o0000OO;
    public final C7781OooO o0000OO0;
    public final SequentialDisposable o0000OOO = new SequentialDisposable();
    public boolean o0000OOo = true;

    public C7950OooO0o0(C7781OooO oooO, C7789OooO0oo oooO0oo) {
        this.o0000OO0 = oooO;
        this.o0000OO = oooO0oo;
    }

    public final void onComplete() {
        if (this.o0000OOo) {
            this.o0000OOo = false;
            this.o0000OO.subscribe(this);
            return;
        }
        this.o0000OO0.onComplete();
    }

    public final void onError(Throwable th) {
        this.o0000OO0.onError(th);
    }

    public final void onNext(Object obj) {
        if (this.o0000OOo) {
            this.o0000OOo = false;
        }
        this.o0000OO0.onNext(obj);
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.o0000OOO.update(wja3o2vx62);
    }
}
