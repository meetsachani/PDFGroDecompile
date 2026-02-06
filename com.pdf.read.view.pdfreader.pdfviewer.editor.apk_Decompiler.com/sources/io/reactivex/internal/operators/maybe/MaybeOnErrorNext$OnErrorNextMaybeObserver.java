package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7924eyd3OXAZgV;

final class MaybeOnErrorNext$OnErrorNextMaybeObserver<T> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0, Wja3o2vx62 {
    private static final long serialVersionUID = 2026620218879969836L;
    final boolean allowFatal;
    final C7783OooO0O0 downstream;
    final C7867SJowARcXwM resumeFunction;

    public MaybeOnErrorNext$OnErrorNextMaybeObserver(C7783OooO0O0 oooO0O0, C7867SJowARcXwM sJowARcXwM, boolean z) {
        this.downstream = oooO0O0;
        this.resumeFunction = sJowARcXwM;
        this.allowFatal = z;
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
        if (this.allowFatal || (th instanceof Exception)) {
            try {
                Object apply = this.resumeFunction.apply(th);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The resumeFunction returned a null MaybeSource");
                C7784OooO0OO oooO0OO = (C7784OooO0OO) apply;
                DisposableHelper.replace(this, (Wja3o2vx62) null);
                ((C7798OyIbF7L6XB) oooO0OO).Wja3o2vx62(new C7924eyd3OXAZgV(this.downstream, (AtomicReference) this, 2));
            } catch (Throwable th2) {
                DxDJysLV5r.OooOoo0(th2);
                this.downstream.onError(new CompositeException(th, th2));
            }
        } else {
            this.downstream.onError(th);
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
