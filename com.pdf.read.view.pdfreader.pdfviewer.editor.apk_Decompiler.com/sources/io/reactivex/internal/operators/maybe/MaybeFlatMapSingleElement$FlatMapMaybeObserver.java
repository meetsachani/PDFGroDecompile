package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7797OooOOo0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7924eyd3OXAZgV;

final class MaybeFlatMapSingleElement$FlatMapMaybeObserver<T, R> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0, Wja3o2vx62 {
    private static final long serialVersionUID = 4827726964688405508L;
    final C7783OooO0O0 downstream;
    final C7867SJowARcXwM mapper;

    public MaybeFlatMapSingleElement$FlatMapMaybeObserver(C7783OooO0O0 oooO0O0, C7867SJowARcXwM sJowARcXwM) {
        this.downstream = oooO0O0;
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
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        try {
            Object apply = this.mapper.apply(t);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null SingleSource");
            ((C7795OooOOOO) ((C7797OooOOo0) apply)).HISPj7KHQ7(new C7924eyd3OXAZgV((AtomicReference) this, this.downstream, 1));
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            onError(th);
        }
    }
}
