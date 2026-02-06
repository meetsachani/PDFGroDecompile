package io.reactivex.rxjava3.internal.operators.completable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class CompletableSubscribeOn$SubscribeOnObserver extends AtomicReference<C9997Wja3o2vx62> implements C8080HISPj7KHQ7, C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 7000911171163930287L;
    final C8080HISPj7KHQ7 downstream;
    final Wja3o2vx62 source;
    final SequentialDisposable task = new SequentialDisposable();

    public CompletableSubscribeOn$SubscribeOnObserver(C8080HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62 wja3o2vx62) {
        this.downstream = hISPj7KHQ7;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
        this.task.dispose();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void run() {
        throw null;
    }
}
