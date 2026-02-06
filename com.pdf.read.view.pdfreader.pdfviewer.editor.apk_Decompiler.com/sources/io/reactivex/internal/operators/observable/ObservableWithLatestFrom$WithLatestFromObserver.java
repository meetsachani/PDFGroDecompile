package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7870eyd3OXAZgV;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class ObservableWithLatestFrom$WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -312246233408980075L;
    final C7870eyd3OXAZgV combiner;
    final C7781OooO downstream;
    final AtomicReference<Wja3o2vx62> other = new AtomicReference<>();
    final AtomicReference<Wja3o2vx62> upstream = new AtomicReference<>();

    public ObservableWithLatestFrom$WithLatestFromObserver(C7781OooO oooO, C7870eyd3OXAZgV eyd3oxazgv) {
        this.downstream = oooO;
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
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The combiner returned a null value");
                this.downstream.onNext(apply);
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                dispose();
                this.downstream.onError(th);
            }
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.upstream, wja3o2vx62);
    }

    public void otherError(Throwable th) {
        DisposableHelper.dispose(this.upstream);
        this.downstream.onError(th);
    }

    public boolean setOther(Wja3o2vx62 wja3o2vx62) {
        return DisposableHelper.setOnce(this.other, wja3o2vx62);
    }
}
