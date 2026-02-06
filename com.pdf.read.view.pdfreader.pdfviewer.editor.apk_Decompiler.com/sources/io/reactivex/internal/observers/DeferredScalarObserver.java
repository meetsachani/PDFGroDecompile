package io.reactivex.internal.observers;

import io.reactivex.internal.disposables.DisposableHelper;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

public abstract class DeferredScalarObserver<T, R> extends DeferredScalarDisposable<R> implements C7781OooO {
    private static final long serialVersionUID = -266195175408988651L;
    protected Wja3o2vx62 upstream;

    public DeferredScalarObserver(C7781OooO oooO) {
        super(oooO);
    }

    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    public void onComplete() {
        T t = this.value;
        if (t != null) {
            this.value = null;
            complete(t);
            return;
        }
        complete();
    }

    public void onError(Throwable th) {
        this.value = null;
        error(th);
    }

    public abstract /* synthetic */ void onNext(Object obj);

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
