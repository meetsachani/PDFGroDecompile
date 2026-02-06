package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableConcatWithCompletable$ConcatWithObserver<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO, C7801Wja3o2vx62, Wja3o2vx62 {
    private static final long serialVersionUID = -1953724749712440952L;
    final C7781OooO downstream;
    boolean inCompletable;
    C7803eyd3OXAZgV other;

    public ObservableConcatWithCompletable$ConcatWithObserver(C7781OooO oooO, C7803eyd3OXAZgV eyd3oxazgv) {
        this.downstream = oooO;
        this.other = eyd3oxazgv;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        if (this.inCompletable) {
            this.downstream.onComplete();
            return;
        }
        this.inCompletable = true;
        DisposableHelper.replace(this, (Wja3o2vx62) null);
        C7803eyd3OXAZgV eyd3oxazgv = this.other;
        this.other = null;
        ((C7780HISPj7KHQ7) eyd3oxazgv).eyd3OXAZgV(this);
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62) && !this.inCompletable) {
            this.downstream.onSubscribe(this);
        }
    }
}
