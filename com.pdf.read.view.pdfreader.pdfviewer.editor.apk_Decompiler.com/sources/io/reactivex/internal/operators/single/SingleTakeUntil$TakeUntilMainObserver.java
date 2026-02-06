package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class SingleTakeUntil$TakeUntilMainObserver<T> extends AtomicReference<Wja3o2vx62> implements C7796OooOOOo, Wja3o2vx62 {
    private static final long serialVersionUID = -622603812305745221L;
    final C7796OooOOOo downstream;
    final SingleTakeUntil$TakeUntilOtherSubscriber other = new SingleTakeUntil$TakeUntilOtherSubscriber(this);

    public SingleTakeUntil$TakeUntilMainObserver(C7796OooOOOo oooOOOo) {
        this.downstream = oooOOOo;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
        this.other.dispose();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onError(Throwable th) {
        this.other.dispose();
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 == disposableHelper || ((Wja3o2vx62) getAndSet(disposableHelper)) == disposableHelper) {
            DxDJysLV5r.OooOOo(th);
        } else {
            this.downstream.onError(th);
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        this.other.dispose();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (((Wja3o2vx62) getAndSet(disposableHelper)) != disposableHelper) {
            this.downstream.onSuccess(t);
        }
    }

    public void otherError(Throwable th) {
        Wja3o2vx62 wja3o2vx62;
        Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx622 == disposableHelper || (wja3o2vx62 = (Wja3o2vx62) getAndSet(disposableHelper)) == disposableHelper) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        if (wja3o2vx62 != null) {
            wja3o2vx62.dispose();
        }
        this.downstream.onError(th);
    }
}
