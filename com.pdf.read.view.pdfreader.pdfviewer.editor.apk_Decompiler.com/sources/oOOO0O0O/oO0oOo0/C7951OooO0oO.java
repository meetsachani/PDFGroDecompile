package oOOO0O0O.oO0OoO0;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OoO0.OooO0oO  reason: case insensitive filesystem */
public final class C7951OooO0oO implements C7781OooO {
    public final AtomicReference o0000OO;
    public final C7781OooO o0000OO0;

    public C7951OooO0oO(C7781OooO oooO, AtomicReference atomicReference) {
        this.o0000OO0 = oooO;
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

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this.o0000OO, wja3o2vx62);
    }
}
