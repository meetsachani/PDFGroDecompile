package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;

final class SingleDoFinally$DoFinallyObserver<T> extends AtomicInteger implements C7796OooOOOo, Wja3o2vx62 {
    private static final long serialVersionUID = 4109457741734051389L;
    final C7796OooOOOo downstream;
    final C7864HISPj7KHQ7 onFinally;
    Wja3o2vx62 upstream;

    public SingleDoFinally$DoFinallyObserver(C7796OooOOOo oooOOOo, C7864HISPj7KHQ7 hISPj7KHQ7) {
        this.downstream = oooOOOo;
        this.onFinally = hISPj7KHQ7;
    }

    public void dispose() {
        this.upstream.dispose();
        runFinally();
    }

    public boolean isDisposed() {
        return this.upstream.isDisposed();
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

    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
        runFinally();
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
