package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableTakeLastTimed$TakeLastTimedObserver<T> extends AtomicBoolean implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final long count;
    final boolean delayError;
    final C8081OooO0Oo downstream;
    Throwable error;
    final C8140cWbN6pumKk queue;
    final OooO0o scheduler;
    final long time;
    final TimeUnit unit;
    C9997Wja3o2vx62 upstream;

    public ObservableTakeLastTimed$TakeLastTimedObserver(C8081OooO0Oo oooO0Oo, long j, long j2, TimeUnit timeUnit, OooO0o oooO0o, int i, boolean z) {
        this.downstream = oooO0Oo;
        this.count = j;
        this.time = j2;
        this.unit = timeUnit;
        this.queue = new C8140cWbN6pumKk(i);
        this.delayError = z;
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void onComplete() {
        drain();
    }

    public void onError(Throwable th) {
        this.error = th;
        drain();
    }

    public void onNext(T t) {
        throw null;
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
