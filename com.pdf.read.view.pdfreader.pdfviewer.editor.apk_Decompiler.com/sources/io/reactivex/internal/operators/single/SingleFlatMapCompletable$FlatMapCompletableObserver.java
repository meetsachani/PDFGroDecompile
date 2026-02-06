package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class SingleFlatMapCompletable$FlatMapCompletableObserver<T> extends AtomicReference<Wja3o2vx62> implements C7796OooOOOo, C7801Wja3o2vx62, Wja3o2vx62 {
    private static final long serialVersionUID = -2177128922851101253L;
    final C7801Wja3o2vx62 downstream;
    final C7867SJowARcXwM mapper;

    public SingleFlatMapCompletable$FlatMapCompletableObserver(C7801Wja3o2vx62 wja3o2vx62, C7867SJowARcXwM sJowARcXwM) {
        this.downstream = wja3o2vx62;
        this.mapper = sJowARcXwM;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        try {
            Object apply = this.mapper.apply(t);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null CompletableSource");
            C7803eyd3OXAZgV eyd3oxazgv = (C7803eyd3OXAZgV) apply;
            if (!isDisposed()) {
                ((C7780HISPj7KHQ7) eyd3oxazgv).eyd3OXAZgV(this);
            }
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            onError(th);
        }
    }
}
