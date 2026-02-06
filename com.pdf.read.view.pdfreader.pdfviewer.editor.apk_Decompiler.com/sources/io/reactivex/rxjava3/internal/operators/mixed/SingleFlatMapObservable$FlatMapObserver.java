package io.reactivex.rxjava3.internal.operators.mixed;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleFlatMapObservable$FlatMapObserver<T, R> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, C8083OooO0oO, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -8948264376121066672L;
    final C8081OooO0Oo downstream;
    final SJowARcXwM mapper;

    public SingleFlatMapObservable$FlatMapObserver(C8081OooO0Oo oooO0Oo, SJowARcXwM sJowARcXwM) {
        this.downstream = oooO0Oo;
        this.mapper = sJowARcXwM;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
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

    public void onNext(R r) {
        this.downstream.onNext(r);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        try {
            Object apply = this.mapper.apply(t);
            Objects.requireNonNull(apply, "The mapper returned a null Publisher");
            OooO0OO oooO0OO = (OooO0OO) apply;
            if (!isDisposed()) {
                oooO0OO.subscribe(this);
            }
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.downstream.onError(th);
        }
    }
}
