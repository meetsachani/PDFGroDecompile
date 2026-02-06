package io.reactivex.rxjava3.internal.observers;

import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    static final int DISPOSED = 4;
    static final int FUSED_CONSUMED = 32;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int TERMINATED = 2;
    private static final long serialVersionUID = -5502432239815349361L;
    protected final C8081OooO0Oo downstream;
    protected T value;

    public DeferredScalarDisposable(C8081OooO0Oo oooO0Oo) {
        this.downstream = oooO0Oo;
    }

    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    public final void complete(T t) {
        int i = get();
        if ((i & 54) == 0) {
            C8081OooO0Oo oooO0Oo = this.downstream;
            if (i == 8) {
                this.value = t;
                lazySet(16);
                oooO0Oo.onNext((Object) null);
            } else {
                lazySet(2);
                oooO0Oo.onNext(t);
            }
            if (get() != 4) {
                oooO0Oo.onComplete();
            }
        }
    }

    public void dispose() {
        set(4);
        this.value = null;
    }

    public final void error(Throwable th) {
        if ((get() & 54) != 0) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        lazySet(2);
        this.downstream.onError(th);
    }

    public final boolean isDisposed() {
        return get() == 4;
    }

    public final boolean isEmpty() {
        return get() != 16;
    }

    public final T poll() {
        if (get() != 16) {
            return null;
        }
        T t = this.value;
        this.value = null;
        lazySet(32);
        return t;
    }

    public final int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean tryDispose() {
        return getAndSet(4) != 4;
    }

    public final void complete() {
        if ((get() & 54) == 0) {
            lazySet(2);
            this.downstream.onComplete();
        }
    }
}
