package io.reactivex.internal.operators.mixed;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class SingleFlatMapObservable$FlatMapObserver<T, R> extends AtomicReference<Wja3o2vx62> implements C7781OooO, C7796OooOOOo, Wja3o2vx62 {
    private static final long serialVersionUID = -8948264376121066672L;
    final C7781OooO downstream;
    final C7867SJowARcXwM mapper;

    public SingleFlatMapObservable$FlatMapObserver(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM) {
        this.downstream = oooO;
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

    public void onNext(R r) {
        this.downstream.onNext(r);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        try {
            Object apply = this.mapper.apply(t);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null Publisher");
            ((C7789OooO0oo) apply).subscribe(this);
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            this.downstream.onError(th);
        }
    }
}
