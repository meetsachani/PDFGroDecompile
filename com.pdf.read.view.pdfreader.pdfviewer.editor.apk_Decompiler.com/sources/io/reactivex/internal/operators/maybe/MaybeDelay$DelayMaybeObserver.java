package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class MaybeDelay$DelayMaybeObserver<T> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0, Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 5566860102500855068L;
    final long delay;
    final C7783OooO0O0 downstream;
    Throwable error;
    final C7793OooOOO scheduler;
    final TimeUnit unit;
    T value;

    public MaybeDelay$DelayMaybeObserver(C7783OooO0O0 oooO0O0, long j, TimeUnit timeUnit, C7793OooOOO oooOOO) {
        this.downstream = oooO0O0;
        this.delay = j;
        this.unit = timeUnit;
        this.scheduler = oooOOO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        schedule();
    }

    public void onError(Throwable th) {
        this.error = th;
        schedule();
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.value = t;
        schedule();
    }

    public void run() {
        Throwable th = this.error;
        if (th != null) {
            this.downstream.onError(th);
            return;
        }
        T t = this.value;
        if (t != null) {
            this.downstream.onSuccess(t);
        } else {
            this.downstream.onComplete();
        }
    }

    public void schedule() {
        DisposableHelper.replace(this, this.scheduler.DxDJysLV5r(this, this.delay, this.unit));
    }
}
