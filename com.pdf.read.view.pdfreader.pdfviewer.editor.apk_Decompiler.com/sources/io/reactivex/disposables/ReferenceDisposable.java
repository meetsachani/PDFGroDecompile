package io.reactivex.disposables;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

abstract class ReferenceDisposable<T> extends AtomicReference<T> implements Wja3o2vx62 {
    private static final long serialVersionUID = 6537757548749041217L;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReferenceDisposable(T t) {
        super(t);
        C7880Wja3o2vx62.Wja3o2vx62(t, "value is null");
    }

    public final void dispose() {
        Object andSet;
        if (get() != null && (andSet = getAndSet((Object) null)) != null) {
            onDisposed(andSet);
        }
    }

    public final boolean isDisposed() {
        return get() == null;
    }

    public abstract void onDisposed(T t);
}
