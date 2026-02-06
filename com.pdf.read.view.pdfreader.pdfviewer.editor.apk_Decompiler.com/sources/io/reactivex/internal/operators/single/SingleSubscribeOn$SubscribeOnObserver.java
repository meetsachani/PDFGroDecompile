package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7797OooOOo0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class SingleSubscribeOn$SubscribeOnObserver<T> extends AtomicReference<Wja3o2vx62> implements C7796OooOOOo, Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 7000911171163930287L;
    final C7796OooOOOo downstream;
    final C7797OooOOo0 source;
    final SequentialDisposable task = new SequentialDisposable();

    public SingleSubscribeOn$SubscribeOnObserver(C7796OooOOOo oooOOOo, C7797OooOOo0 oooOOo0) {
        this.downstream = oooOOOo;
        this.source = oooOOo0;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
        this.task.dispose();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }

    public void run() {
        ((C7795OooOOOO) this.source).HISPj7KHQ7(this);
    }
}
