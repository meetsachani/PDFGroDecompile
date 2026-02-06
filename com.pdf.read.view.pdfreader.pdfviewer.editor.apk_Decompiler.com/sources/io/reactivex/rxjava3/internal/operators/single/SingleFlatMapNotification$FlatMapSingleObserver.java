package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleFlatMapNotification$FlatMapSingleObserver<T, R> extends AtomicReference<C9997Wja3o2vx62> implements C8083OooO0oO, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 4375739915521278546L;
    final C8083OooO0oO downstream;
    final SJowARcXwM onErrorMapper;
    final SJowARcXwM onSuccessMapper;
    C9997Wja3o2vx62 upstream;

    public SingleFlatMapNotification$FlatMapSingleObserver(C8083OooO0oO oooO0oO, SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2) {
        this.downstream = oooO0oO;
        this.onSuccessMapper = sJowARcXwM;
        this.onErrorMapper = sJowARcXwM2;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
        this.upstream.dispose();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onError(Throwable th) {
        try {
            Object apply = this.onErrorMapper.apply(th);
            Objects.requireNonNull(apply, "The onErrorMapper returned a null SingleSource");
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
            Objects.requireNonNull(apply, "The onSuccessMapper returned a null SingleSource");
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
