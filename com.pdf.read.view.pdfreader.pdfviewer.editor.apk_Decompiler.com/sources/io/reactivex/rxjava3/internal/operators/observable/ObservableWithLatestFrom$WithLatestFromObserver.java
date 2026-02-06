package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0O00.C8096eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableWithLatestFrom$WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -312246233408980075L;
    final C8096eyd3OXAZgV combiner;
    final C8081OooO0Oo downstream;
    final AtomicReference<C9997Wja3o2vx62> other = new AtomicReference<>();
    final AtomicReference<C9997Wja3o2vx62> upstream = new AtomicReference<>();

    public ObservableWithLatestFrom$WithLatestFromObserver(C8081OooO0Oo oooO0Oo, C8096eyd3OXAZgV eyd3oxazgv) {
        this.downstream = oooO0Oo;
        this.combiner = eyd3oxazgv;
    }

    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this.other);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    public void onComplete() {
        DisposableHelper.dispose(this.other);
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this.other);
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        Object obj = get();
        if (obj != null) {
            try {
                Object apply = this.combiner.apply(t, obj);
                Objects.requireNonNull(apply, "The combiner returned a null value");
                this.downstream.onNext(apply);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                dispose();
                this.downstream.onError(th);
            }
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.upstream, wja3o2vx62);
    }

    public void otherError(Throwable th) {
        DisposableHelper.dispose(this.upstream);
        this.downstream.onError(th);
    }

    public boolean setOther(C9997Wja3o2vx62 wja3o2vx62) {
        return DisposableHelper.setOnce(this.other, wja3o2vx62);
    }
}
