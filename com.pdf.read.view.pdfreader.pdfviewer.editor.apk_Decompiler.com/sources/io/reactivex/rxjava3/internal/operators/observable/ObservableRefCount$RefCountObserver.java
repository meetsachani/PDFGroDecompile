package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0OOo.C8118BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableRefCount$RefCountObserver<T> extends AtomicBoolean implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -7419642935409022375L;
    final ObservableRefCount$RefConnection connection;
    final C8081OooO0Oo downstream;
    final C8118BsUTWEAMAI parent;
    C9997Wja3o2vx62 upstream;

    public ObservableRefCount$RefCountObserver(C8081OooO0Oo oooO0Oo, C8118BsUTWEAMAI bsUTWEAMAI, ObservableRefCount$RefConnection observableRefCount$RefConnection) {
        this.downstream = oooO0Oo;
        this.connection = observableRefCount$RefConnection;
    }

    public void dispose() {
        this.upstream.dispose();
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    public void onComplete() {
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    public void onError(Throwable th) {
        if (!compareAndSet(false, true)) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        throw null;
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
