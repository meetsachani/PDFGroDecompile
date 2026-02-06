package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class CompletableDelay$Delay extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62, Runnable, Wja3o2vx62 {
    private static final long serialVersionUID = 465972761105851022L;
    final long delay;
    final boolean delayError;
    final C7801Wja3o2vx62 downstream;
    Throwable error;
    final C7793OooOOO scheduler;
    final TimeUnit unit;

    public CompletableDelay$Delay(C7801Wja3o2vx62 wja3o2vx62, long j, TimeUnit timeUnit, C7793OooOOO oooOOO, boolean z) {
        this.downstream = wja3o2vx62;
        this.delay = j;
        this.unit = timeUnit;
        this.scheduler = oooOOO;
        this.delayError = z;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        DisposableHelper.replace(this, this.scheduler.DxDJysLV5r(this, this.delay, this.unit));
    }

    public void onError(Throwable th) {
        this.error = th;
        DisposableHelper.replace(this, this.scheduler.DxDJysLV5r(this, this.delayError ? this.delay : 0, this.unit));
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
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
