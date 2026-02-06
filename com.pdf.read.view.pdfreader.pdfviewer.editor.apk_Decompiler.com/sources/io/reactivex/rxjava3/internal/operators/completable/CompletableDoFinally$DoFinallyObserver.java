package io.reactivex.rxjava3.internal.operators.completable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8092HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class CompletableDoFinally$DoFinallyObserver extends AtomicInteger implements C8080HISPj7KHQ7, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 4109457741734051389L;
    final C8080HISPj7KHQ7 downstream;
    final C8092HISPj7KHQ7 onFinally;
    C9997Wja3o2vx62 upstream;

    public CompletableDoFinally$DoFinallyObserver(C8080HISPj7KHQ7 hISPj7KHQ7, C8092HISPj7KHQ7 hISPj7KHQ72) {
        this.downstream = hISPj7KHQ7;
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

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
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
