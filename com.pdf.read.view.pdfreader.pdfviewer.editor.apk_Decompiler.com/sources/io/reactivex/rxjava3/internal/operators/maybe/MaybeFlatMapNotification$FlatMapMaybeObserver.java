package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0O00.OooO00o;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeFlatMapNotification$FlatMapMaybeObserver<T, R> extends AtomicReference<C9997Wja3o2vx62> implements cWbN6pumKk, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 4375739915521278546L;
    final cWbN6pumKk downstream;
    final OooO00o onCompleteSupplier;
    final SJowARcXwM onErrorMapper;
    final SJowARcXwM onSuccessMapper;
    C9997Wja3o2vx62 upstream;

    public MaybeFlatMapNotification$FlatMapMaybeObserver(cWbN6pumKk cwbn6pumkk, SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, OooO00o oooO00o) {
        this.downstream = cwbn6pumkk;
        this.onSuccessMapper = sJowARcXwM;
        this.onErrorMapper = sJowARcXwM2;
        this.onCompleteSupplier = oooO00o;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
        this.upstream.dispose();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        try {
            Object obj = this.onCompleteSupplier.get();
            Objects.requireNonNull(obj, "The onCompleteSupplier returned a null MaybeSource");
            C8900eyd3OXAZgV.OooO0O0(obj);
            if (!isDisposed()) {
                throw null;
            }
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.downstream.onError(th);
        }
    }

    public void onError(Throwable th) {
        try {
            Object apply = this.onErrorMapper.apply(th);
            Objects.requireNonNull(apply, "The onErrorMapper returned a null MaybeSource");
            C8900eyd3OXAZgV.OooO0O0(apply);
            if (!isDisposed()) {
                throw null;
            }
        } catch (Throwable th2) {
            C3607eyd3OXAZgV.Oooo0OO(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        try {
            Object apply = this.onSuccessMapper.apply(t);
            Objects.requireNonNull(apply, "The onSuccessMapper returned a null MaybeSource");
            C8900eyd3OXAZgV.OooO0O0(apply);
            if (!isDisposed()) {
                throw null;
            }
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.downstream.onError(th);
        }
    }
}
