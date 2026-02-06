package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7797OooOOo0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class MaybeSwitchIfEmptySingle$SwitchIfEmptyMaybeObserver<T> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0, Wja3o2vx62 {
    private static final long serialVersionUID = 4603919676453758899L;
    final C7796OooOOOo downstream;
    final C7797OooOOo0 other;

    public MaybeSwitchIfEmptySingle$SwitchIfEmptyMaybeObserver(C7796OooOOOo oooOOOo, C7797OooOOo0 oooOOo0) {
        this.downstream = oooOOOo;
        this.other = oooOOo0;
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
            ((C7795OooOOOO) this.other).HISPj7KHQ7(new oOOO0O0O.oO0Oo0.Wja3o2vx62(this.downstream, this));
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
