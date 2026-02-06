package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7797OooOOo0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class SingleResumeNext$ResumeMainSingleObserver<T> extends AtomicReference<Wja3o2vx62> implements C7796OooOOOo, Wja3o2vx62 {
    private static final long serialVersionUID = -5314538511045349925L;
    final C7796OooOOOo downstream;
    final C7867SJowARcXwM nextFunction;

    public SingleResumeNext$ResumeMainSingleObserver(C7796OooOOOo oooOOOo, C7867SJowARcXwM sJowARcXwM) {
        this.downstream = oooOOOo;
        this.nextFunction = sJowARcXwM;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onError(Throwable th) {
        try {
            Object apply = this.nextFunction.apply(th);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The nextFunction returned a null SingleSource.");
            ((C7795OooOOOO) ((C7797OooOOo0) apply)).HISPj7KHQ7(new oOOO0O0O.oO0Oo0.Wja3o2vx62(this, this.downstream, 0));
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }
}
