package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class SingleTimer$TimerDisposable extends AtomicReference<Wja3o2vx62> implements Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 8465401857522493082L;
    final C7796OooOOOo downstream;

    public SingleTimer$TimerDisposable(C7796OooOOOo oooOOOo) {
        this.downstream = oooOOOo;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void run() {
        this.downstream.onSuccess(0L);
    }

    public void setFuture(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }
}
