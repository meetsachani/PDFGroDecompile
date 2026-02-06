package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeDelay$DelayMaybeObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements cWbN6pumKk, C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 5566860102500855068L;
    final long delay;
    final boolean delayError;
    final cWbN6pumKk downstream;
    Throwable error;
    final OooO0o scheduler;
    final TimeUnit unit;
    T value;

    public MaybeDelay$DelayMaybeObserver(cWbN6pumKk cwbn6pumkk, long j, TimeUnit timeUnit, OooO0o oooO0o, boolean z) {
        this.downstream = cwbn6pumkk;
        this.delay = j;
        this.unit = timeUnit;
        this.delayError = z;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        schedule(this.delay);
    }

    public void onError(Throwable th) {
        this.error = th;
        schedule(this.delayError ? this.delay : 0);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.value = t;
        schedule(this.delay);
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

    public void schedule(long j) {
        throw null;
    }
}
