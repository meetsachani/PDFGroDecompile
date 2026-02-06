package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;

final class CompletableDoFinally$DoFinallyObserver extends AtomicInteger implements C7801Wja3o2vx62, Wja3o2vx62 {
    private static final long serialVersionUID = 4109457741734051389L;
    final C7801Wja3o2vx62 downstream;
    final C7864HISPj7KHQ7 onFinally;
    Wja3o2vx62 upstream;

    public CompletableDoFinally$DoFinallyObserver(C7801Wja3o2vx62 wja3o2vx62, C7864HISPj7KHQ7 hISPj7KHQ7) {
        this.downstream = wja3o2vx62;
        this.onFinally = hISPj7KHQ7;
    }

    public void dispose() {
        this.upstream.dispose();
        runFinally();
    }

    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    public void onComplete() {
        this.downstream.onComplete();
        runFinally();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
        runFinally();
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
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
