package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7924eyd3OXAZgV;

final class MaybeSwitchIfEmpty$SwitchIfEmptyMaybeObserver<T> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0, Wja3o2vx62 {
    private static final long serialVersionUID = -2223459372976438024L;
    final C7783OooO0O0 downstream;
    final C7784OooO0OO other;

    public MaybeSwitchIfEmpty$SwitchIfEmptyMaybeObserver(C7783OooO0O0 oooO0O0, C7784OooO0OO oooO0OO) {
        this.downstream = oooO0O0;
        this.other = oooO0OO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) get();
        if (wja3o2vx62 != DisposableHelper.DISPOSED && compareAndSet(wja3o2vx62, (Object) null)) {
            ((C7798OyIbF7L6XB) this.other).Wja3o2vx62(new C7924eyd3OXAZgV(this.downstream, (AtomicReference) this, 3));
        }
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }
}
