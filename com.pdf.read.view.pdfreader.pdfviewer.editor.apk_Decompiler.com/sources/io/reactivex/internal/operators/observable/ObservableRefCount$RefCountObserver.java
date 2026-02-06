package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoO0.C7948OooO0Oo;

final class ObservableRefCount$RefCountObserver<T> extends AtomicBoolean implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -7419642935409022375L;
    final ObservableRefCount$RefConnection connection;
    final C7781OooO downstream;
    final C7948OooO0Oo parent;
    Wja3o2vx62 upstream;

    public ObservableRefCount$RefCountObserver(C7781OooO oooO, C7948OooO0Oo oooO0Oo, ObservableRefCount$RefConnection observableRefCount$RefConnection) {
        this.downstream = oooO;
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
            DxDJysLV5r.OooOOo(th);
            return;
        }
        throw null;
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
