package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

abstract class ObservableSampleWithObservable$SampleMainObserver<T> extends AtomicReference<T> implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -3517602651313910099L;
    final C7781OooO downstream;
    final AtomicReference<Wja3o2vx62> other = new AtomicReference<>();
    final C7789OooO0oo sampler;
    Wja3o2vx62 upstream;

    public ObservableSampleWithObservable$SampleMainObserver(C7781OooO oooO, C7789OooO0oo oooO0oo) {
        this.downstream = oooO;
        this.sampler = oooO0oo;
    }

    public void complete() {
        this.upstream.dispose();
        completion();
    }

    public abstract void completion();

    public void dispose() {
        DisposableHelper.dispose(this.other);
        this.upstream.dispose();
    }

    public void emit() {
        Object andSet = getAndSet((Object) null);
        if (andSet != null) {
            this.downstream.onNext(andSet);
        }
    }

    public void error(Throwable th) {
        this.upstream.dispose();
        this.downstream.onError(th);
    }

    public boolean isDisposed() {
        return this.other.get() == DisposableHelper.DISPOSED;
    }

    public void onComplete() {
        DisposableHelper.dispose(this.other);
        completion();
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this.other);
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        lazySet(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
            if (this.other.get() == null) {
                this.sampler.subscribe(new BsUTWEAMAI(this));
            }
        }
    }

    public abstract void run();

    public boolean setOther(Wja3o2vx62 wja3o2vx62) {
        return DisposableHelper.setOnce(this.other, wja3o2vx62);
    }
}
