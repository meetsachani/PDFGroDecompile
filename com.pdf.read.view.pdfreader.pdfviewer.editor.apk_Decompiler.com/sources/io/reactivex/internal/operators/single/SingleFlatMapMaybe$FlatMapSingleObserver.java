package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7924eyd3OXAZgV;

final class SingleFlatMapMaybe$FlatMapSingleObserver<T, R> extends AtomicReference<Wja3o2vx62> implements C7796OooOOOo, Wja3o2vx62 {
    private static final long serialVersionUID = -5843758257109742742L;
    final C7783OooO0O0 downstream;
    final C7867SJowARcXwM mapper;

    public SingleFlatMapMaybe$FlatMapSingleObserver(C7783OooO0O0 oooO0O0, C7867SJowARcXwM sJowARcXwM) {
        this.downstream = oooO0O0;
        this.mapper = sJowARcXwM;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        try {
            Object apply = this.mapper.apply(t);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null MaybeSource");
            C7784OooO0OO oooO0OO = (C7784OooO0OO) apply;
            if (!isDisposed()) {
                ((C7798OyIbF7L6XB) oooO0OO).Wja3o2vx62(new C7924eyd3OXAZgV((AtomicReference) this, this.downstream, 4));
            }
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            onError(th);
        }
    }
}
