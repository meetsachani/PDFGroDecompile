package io.reactivex.rxjava3.internal.operators.completable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class CompletableDelay$Delay extends AtomicReference<C9997Wja3o2vx62> implements C8080HISPj7KHQ7, Runnable, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 465972761105851022L;
    final long delay;
    final boolean delayError;
    final C8080HISPj7KHQ7 downstream;
    Throwable error;
    final OooO0o scheduler;
    final TimeUnit unit;

    public CompletableDelay$Delay(C8080HISPj7KHQ7 hISPj7KHQ7, long j, TimeUnit timeUnit, OooO0o oooO0o, boolean z) {
        this.downstream = hISPj7KHQ7;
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
        throw null;
    }

    public void onError(Throwable th) {
        this.error = th;
        throw null;
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void run() {
        Throwable th = this.error;
        this.error = null;
        if (th != null) {
            this.downstream.onError(th);
        } else {
            this.downstream.onComplete();
        }
    }
}
