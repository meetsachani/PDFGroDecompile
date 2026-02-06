package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0o0ooO.C8166OyIbF7L6XB;

final class ObservableRepeatWhen$RepeatWhenObserver<T> extends AtomicInteger implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = 802743776666017014L;
    volatile boolean active;
    final C7781OooO downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final ObservableRepeatWhen$RepeatWhenObserver<T>.InnerRepeatObserver inner = new InnerRepeatObserver();
    final C8166OyIbF7L6XB signaller;
    final C7789OooO0oo source;
    final AtomicReference<Wja3o2vx62> upstream = new AtomicReference<>();
    final AtomicInteger wip = new AtomicInteger();

    public final class InnerRepeatObserver extends AtomicReference<Wja3o2vx62> implements C7781OooO {
        private static final long serialVersionUID = 3254781284376480842L;

        public InnerRepeatObserver() {
        }

        public void onComplete() {
            ObservableRepeatWhen$RepeatWhenObserver.this.innerComplete();
        }

        public void onError(Throwable th) {
            ObservableRepeatWhen$RepeatWhenObserver.this.innerError(th);
        }

        public void onNext(Object obj) {
            ObservableRepeatWhen$RepeatWhenObserver.this.innerNext();
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }
    }

    public ObservableRepeatWhen$RepeatWhenObserver(C7781OooO oooO, C8166OyIbF7L6XB oyIbF7L6XB, C7789OooO0oo oooO0oo) {
        this.downstream = oooO;
        this.signaller = oyIbF7L6XB;
        this.source = oooO0oo;
    }

    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this.inner);
    }

    public void innerComplete() {
        DisposableHelper.dispose(this.upstream);
        C6676OooO0o.o000OOo(this.downstream, this, this.error);
    }

    public void innerError(Throwable th) {
        DisposableHelper.dispose(this.upstream);
        C6676OooO0o.o000000O(this.downstream, th, this, this.error);
    }

    public void innerNext() {
        subscribeNext();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    public void onComplete() {
        DisposableHelper.replace(this.upstream, (Wja3o2vx62) null);
        this.active = false;
        this.signaller.onNext(0);
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this.inner);
        C6676OooO0o.o000000O(this.downstream, th, this, this.error);
    }

    public void onNext(T t) {
        C6676OooO0o.o00000(this.downstream, t, this, this.error);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.upstream, wja3o2vx62);
    }

    public void subscribeNext() {
        if (this.wip.getAndIncrement() == 0) {
            while (!isDisposed()) {
                if (!this.active) {
                    this.active = true;
                    this.source.subscribe(this);
                }
                if (this.wip.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }
}
