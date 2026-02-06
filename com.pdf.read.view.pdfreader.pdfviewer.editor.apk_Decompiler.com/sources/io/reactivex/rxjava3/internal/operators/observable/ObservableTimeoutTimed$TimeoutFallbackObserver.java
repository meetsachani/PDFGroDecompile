package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0OOo.C8125SJowARcXwM;
import oOOO0O0O.oO0o0OOo.C8127cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableTimeoutTimed$TimeoutFallbackObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, C9997Wja3o2vx62, C8125SJowARcXwM {
    private static final long serialVersionUID = 3764492702657003550L;
    final C8081OooO0Oo downstream;
    OooO0OO fallback;
    final AtomicLong index = new AtomicLong();
    final SequentialDisposable task = new SequentialDisposable();
    final long timeout;
    final TimeUnit unit;
    final AtomicReference<C9997Wja3o2vx62> upstream = new AtomicReference<>();
    final C8082OooO0o0 worker;

    public ObservableTimeoutTimed$TimeoutFallbackObserver(C8081OooO0Oo oooO0Oo, long j, TimeUnit timeUnit, C8082OooO0o0 oooO0o0, OooO0OO oooO0OO) {
        this.downstream = oooO0Oo;
        this.timeout = j;
        this.unit = timeUnit;
        this.fallback = oooO0OO;
    }

    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
        throw null;
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
            throw null;
        }
    }

    public void onError(Throwable th) {
        if (this.index.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        this.task.dispose();
        this.downstream.onError(th);
        throw null;
    }

    public void onNext(T t) {
        long j = this.index.get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (this.index.compareAndSet(j, j2)) {
                ((C9997Wja3o2vx62) this.task.get()).dispose();
                this.downstream.onNext(t);
                startTimeout(j2);
            }
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.upstream, wja3o2vx62);
    }

    public void onTimeout(long j) {
        if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
            DisposableHelper.dispose(this.upstream);
            OooO0OO oooO0OO = this.fallback;
            this.fallback = null;
            oooO0OO.subscribe(new C8127cWbN6pumKk(this.downstream, this));
            throw null;
        }
    }

    public void startTimeout(long j) {
        throw null;
    }
}
