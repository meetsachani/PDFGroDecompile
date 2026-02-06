package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;
import oOOO0O0O.oO0Oo00.C7898Wja3o2vx62;

final class ObservableDoFinally$DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements C7781OooO {
    private static final long serialVersionUID = 4109457741734051389L;
    final C7781OooO downstream;
    final C7864HISPj7KHQ7 onFinally;
    C7898Wja3o2vx62 qd;
    boolean syncFused;
    Wja3o2vx62 upstream;

    public ObservableDoFinally$DoFinallyObserver(C7781OooO oooO, C7864HISPj7KHQ7 hISPj7KHQ7) {
        this.downstream = oooO;
        this.onFinally = hISPj7KHQ7;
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

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            if (wja3o2vx62 instanceof C7898Wja3o2vx62) {
                this.qd = (C7898Wja3o2vx62) wja3o2vx62;
            }
            this.downstream.onSubscribe(this);
        }
    }

    public T poll() throws Exception {
        T poll = this.qd.poll();
        if (poll == null && this.syncFused) {
            runFinally();
        }
        return poll;
    }

    public int requestFusion(int i) {
        C7898Wja3o2vx62 wja3o2vx62 = this.qd;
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
                this.onFinally.run();
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                DxDJysLV5r.OooOOo(th);
            }
        }
    }
}
