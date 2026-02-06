package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleFlatMapCompletable$FlatMapCompletableObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8083OooO0oO, C8080HISPj7KHQ7, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -2177128922851101253L;
    final C8080HISPj7KHQ7 downstream;
    final SJowARcXwM mapper;

    public SingleFlatMapCompletable$FlatMapCompletableObserver(C8080HISPj7KHQ7 hISPj7KHQ7, SJowARcXwM sJowARcXwM) {
        this.downstream = hISPj7KHQ7;
        this.mapper = sJowARcXwM;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        try {
            Object apply = this.mapper.apply(t);
            Objects.requireNonNull(apply, "The mapper returned a null CompletableSource");
            C8900eyd3OXAZgV.OooO0O0(apply);
            if (!isDisposed()) {
                throw null;
            }
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            onError(th);
        }
    }
}
