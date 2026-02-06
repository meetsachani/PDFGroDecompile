package oOOO0O0O.oO0o0OOo;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0o0OOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C8127cWbN6pumKk implements C8081OooO0Oo {
    public final AtomicReference o0000OO;
    public final C8081OooO0Oo o0000OO0;

    public C8127cWbN6pumKk(C8081OooO0Oo oooO0Oo, AtomicReference atomicReference) {
        this.o0000OO0 = oooO0Oo;
        this.o0000OO = atomicReference;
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

    public final void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this.o0000OO, wja3o2vx62);
    }
}
