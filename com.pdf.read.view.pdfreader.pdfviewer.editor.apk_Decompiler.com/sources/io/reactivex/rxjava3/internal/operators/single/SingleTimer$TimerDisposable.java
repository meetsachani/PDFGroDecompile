package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleTimer$TimerDisposable extends AtomicReference<C9997Wja3o2vx62> implements C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 8465401857522493082L;
    final C8083OooO0oO downstream;

    public SingleTimer$TimerDisposable(C8083OooO0oO oooO0oO) {
        this.downstream = oooO0oO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void run() {
        this.downstream.onSuccess(0L);
    }

    public void setFuture(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }
}
