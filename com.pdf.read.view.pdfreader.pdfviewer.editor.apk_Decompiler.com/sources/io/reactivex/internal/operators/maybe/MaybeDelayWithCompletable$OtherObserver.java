package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7924eyd3OXAZgV;

final class MaybeDelayWithCompletable$OtherObserver<T> extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62, Wja3o2vx62 {
    private static final long serialVersionUID = 703409937383992161L;
    final C7783OooO0O0 downstream;
    final C7784OooO0OO source;

    public MaybeDelayWithCompletable$OtherObserver(C7783OooO0O0 oooO0O0, C7784OooO0OO oooO0OO) {
        this.downstream = oooO0O0;
        this.source = oooO0OO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        ((C7798OyIbF7L6XB) this.source).Wja3o2vx62(new C7924eyd3OXAZgV((AtomicReference) this, this.downstream, 0));
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }
}
