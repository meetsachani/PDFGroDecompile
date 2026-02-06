package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0O00.C8092HISPj7KHQ7;
import oOOO0O0O.oO0o0o0.C8139Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableDoFinally$DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements C8081OooO0Oo {
    private static final long serialVersionUID = 4109457741734051389L;
    final C8081OooO0Oo downstream;
    final C8092HISPj7KHQ7 onFinally;
    C8139Wja3o2vx62 qd;
    boolean syncFused;
    C9997Wja3o2vx62 upstream;

    public ObservableDoFinally$DoFinallyObserver(C8081OooO0Oo oooO0Oo, C8092HISPj7KHQ7 hISPj7KHQ7) {
        this.downstream = oooO0Oo;
    }

    public void clear() {
        this.qd.clear();
    }

    public void dispose() {
        this.upstream.dispose();
        runFinally();
    }

    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    public boolean isEmpty() {
        return this.qd.isEmpty();
    }

    public void onComplete() {
        this.downstream.onComplete();
        runFinally();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
        runFinally();
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            if (wja3o2vx62 instanceof C8139Wja3o2vx62) {
                this.qd = (C8139Wja3o2vx62) wja3o2vx62;
            }
            this.downstream.onSubscribe(this);
        }
    }

    public T poll() throws Throwable {
        T poll = this.qd.poll();
        if (poll == null && this.syncFused) {
            runFinally();
        }
        return poll;
    }

    public int requestFusion(int i) {
        C8139Wja3o2vx62 wja3o2vx62 = this.qd;
        boolean z = false;
        if (wja3o2vx62 == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = wja3o2vx62.requestFusion(i);
        if (requestFusion != 0) {
            if (requestFusion == 1) {
                z = true;
            }
            this.syncFused = z;
        }
        return requestFusion;
    }

    public void runFinally() {
        if (compareAndSet(0, 1)) {
            try {
                this.onFinally.getClass();
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                C8252OooO0OO.OooOo00(th);
            }
        }
    }
}
