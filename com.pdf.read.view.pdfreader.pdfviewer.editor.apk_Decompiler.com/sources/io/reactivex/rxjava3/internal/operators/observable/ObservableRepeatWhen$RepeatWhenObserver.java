package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.subjects.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0oO.cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableRepeatWhen$RepeatWhenObserver<T> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 802743776666017014L;
    volatile boolean active;
    final C8081OooO0Oo downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final ObservableRepeatWhen$RepeatWhenObserver<T>.InnerRepeatObserver inner = new InnerRepeatObserver();
    final cWbN6pumKk signaller;
    final OooO0OO source;
    final AtomicReference<C9997Wja3o2vx62> upstream = new AtomicReference<>();
    final AtomicInteger wip = new AtomicInteger();

    public final class InnerRepeatObserver extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo {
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

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }
    }

    public ObservableRepeatWhen$RepeatWhenObserver(C8081OooO0Oo oooO0Oo, cWbN6pumKk cwbn6pumkk, OooO0OO oooO0OO) {
        this.downstream = oooO0Oo;
        this.signaller = cwbn6pumkk;
        this.source = oooO0OO;
    }

    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this.inner);
    }

    public void innerComplete() {
        DisposableHelper.dispose(this.upstream);
        C5505OooOOO0.o0O0O00(this.downstream, this, this.error);
    }

    public void innerError(Throwable th) {
        DisposableHelper.dispose(this.upstream);
        C5505OooOOO0.o000000(this.downstream, th, this, this.error);
    }

    public void innerNext() {
        subscribeNext();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    public void onComplete() {
        DisposableHelper.replace(this.upstream, (C9997Wja3o2vx62) null);
        this.active = false;
        ((HISPj7KHQ7) this.signaller).onNext(0);
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this.inner);
        C5505OooOOO0.o000000(this.downstream, th, this, this.error);
    }

    public void onNext(T t) {
        C5505OooOOO0.o000000o(this.downstream, t, this, this.error);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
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
