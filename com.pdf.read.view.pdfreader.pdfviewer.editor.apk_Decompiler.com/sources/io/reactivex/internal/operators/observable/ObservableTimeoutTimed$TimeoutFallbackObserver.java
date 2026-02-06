package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0O0Oo.C3813Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoO0.C7951OooO0oO;
import oOOO0O0O.oO0OoO0.C7952OooO0oo;

final class ObservableTimeoutTimed$TimeoutFallbackObserver<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO, Wja3o2vx62, C7952OooO0oo {
    private static final long serialVersionUID = 3764492702657003550L;
    final C7781OooO downstream;
    C7789OooO0oo fallback;
    final AtomicLong index = new AtomicLong();
    final SequentialDisposable task = new SequentialDisposable();
    final long timeout;
    final TimeUnit unit;
    final AtomicReference<Wja3o2vx62> upstream = new AtomicReference<>();
    final C7794OooOOO0 worker;

    public ObservableTimeoutTimed$TimeoutFallbackObserver(C7781OooO oooO, long j, TimeUnit timeUnit, C7794OooOOO0 oooOOO0, C7789OooO0oo oooO0oo) {
        this.downstream = oooO;
        this.timeout = j;
        this.unit = timeUnit;
        this.worker = oooOOO0;
        this.fallback = oooO0oo;
    }

    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
        this.worker.dispose();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
            this.worker.dispose();
        }
    }

    public void onError(Throwable th) {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onError(th);
            this.worker.dispose();
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        long j = this.index.get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (this.index.compareAndSet(j, j2)) {
                ((Wja3o2vx62) this.task.get()).dispose();
                this.downstream.onNext(t);
                startTimeout(j2);
            }
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.upstream, wja3o2vx62);
    }

    public void onTimeout(long j) {
        if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
            DisposableHelper.dispose(this.upstream);
            C7789OooO0oo oooO0oo = this.fallback;
            this.fallback = null;
            oooO0oo.subscribe(new C7951OooO0oO(this.downstream, this));
            this.worker.dispose();
        }
    }

    public void startTimeout(long j) {
        this.task.replace(this.worker.Wja3o2vx62(new C3813Wja3o2vx62(j, (Object) this, 3), this.timeout, this.unit));
    }
}
