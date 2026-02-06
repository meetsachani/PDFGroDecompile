package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7797OooOOo0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableConcatWithSingle$ConcatWithObserver<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO, C7796OooOOOo, Wja3o2vx62 {
    private static final long serialVersionUID = -1953724749712440952L;
    final C7781OooO downstream;
    boolean inSingle;
    C7797OooOOo0 other;

    public ObservableConcatWithSingle$ConcatWithObserver(C7781OooO oooO, C7797OooOOo0 oooOOo0) {
        this.downstream = oooO;
        this.other = oooOOo0;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        this.inSingle = true;
        DisposableHelper.replace(this, (Wja3o2vx62) null);
        C7797OooOOo0 oooOOo0 = this.other;
        this.other = null;
        ((C7795OooOOOO) oooOOo0).HISPj7KHQ7(this);
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62) && !this.inSingle) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.downstream.onNext(t);
        this.downstream.onComplete();
    }
}
