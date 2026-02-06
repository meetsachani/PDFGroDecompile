package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class MaybeFlatMapNotification$FlatMapMaybeObserver<T, R> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0, Wja3o2vx62 {
    private static final long serialVersionUID = 4375739915521278546L;
    final C7783OooO0O0 downstream;
    final Callable<? extends C7784OooO0OO> onCompleteSupplier;
    final C7867SJowARcXwM onErrorMapper;
    final C7867SJowARcXwM onSuccessMapper;
    Wja3o2vx62 upstream;

    public MaybeFlatMapNotification$FlatMapMaybeObserver(C7783OooO0O0 oooO0O0, C7867SJowARcXwM sJowARcXwM, C7867SJowARcXwM sJowARcXwM2, Callable<? extends C7784OooO0OO> callable) {
        this.downstream = oooO0O0;
        this.onSuccessMapper = sJowARcXwM;
        this.onErrorMapper = sJowARcXwM2;
        this.onCompleteSupplier = callable;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
        this.upstream.dispose();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        try {
            Object call = this.onCompleteSupplier.call();
            C7880Wja3o2vx62.Wja3o2vx62(call, "The onCompleteSupplier returned a null MaybeSource");
            ((C7798OyIbF7L6XB) ((C7784OooO0OO) call)).Wja3o2vx62(new eyd3OXAZgV(this, 0));
        } catch (Exception e) {
            DxDJysLV5r.OooOoo0(e);
            this.downstream.onError(e);
        }
    }

    public void onError(Throwable th) {
        try {
            Object apply = this.onErrorMapper.apply(th);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The onErrorMapper returned a null MaybeSource");
            ((C7798OyIbF7L6XB) ((C7784OooO0OO) apply)).Wja3o2vx62(new eyd3OXAZgV(this, 0));
        } catch (Exception e) {
            DxDJysLV5r.OooOoo0(e);
            this.downstream.onError(new CompositeException(th, e));
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        try {
            Object apply = this.onSuccessMapper.apply(t);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The onSuccessMapper returned a null MaybeSource");
            ((C7798OyIbF7L6XB) ((C7784OooO0OO) apply)).Wja3o2vx62(new eyd3OXAZgV(this, 0));
        } catch (Exception e) {
            DxDJysLV5r.OooOoo0(e);
            this.downstream.onError(e);
        }
    }
}
