package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoO0.C7949OooO0o;

final class ObservableTimeout$TimeoutObserver<T> extends AtomicLong implements C7781OooO, Wja3o2vx62, C7949OooO0o {
    private static final long serialVersionUID = 3764492702657003550L;
    final C7781OooO downstream;
    final C7867SJowARcXwM itemTimeoutIndicator;
    final SequentialDisposable task = new SequentialDisposable();
    final AtomicReference<Wja3o2vx62> upstream = new AtomicReference<>();

    public ObservableTimeout$TimeoutObserver(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM) {
        this.downstream = oooO;
        this.itemTimeoutIndicator = sJowARcXwM;
    }

    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        this.task.dispose();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    public void onComplete() {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onError(th);
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        long j = get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (compareAndSet(j, j2)) {
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.task.get();
                if (wja3o2vx62 != null) {
                    wja3o2vx62.dispose();
                }
                this.downstream.onNext(t);
                try {
                    Object apply = this.itemTimeoutIndicator.apply(t);
                    C7880Wja3o2vx62.Wja3o2vx62(apply, "The itemTimeoutIndicator returned a null ObservableSource.");
                    C7789OooO0oo oooO0oo = (C7789OooO0oo) apply;
                    ObservableTimeout$TimeoutConsumer observableTimeout$TimeoutConsumer = new ObservableTimeout$TimeoutConsumer(j2, this);
                    if (this.task.replace(observableTimeout$TimeoutConsumer)) {
                        oooO0oo.subscribe(observableTimeout$TimeoutConsumer);
                    }
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    this.upstream.get().dispose();
                    getAndSet(Long.MAX_VALUE);
                    this.downstream.onError(th);
                }
            }
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.upstream, wja3o2vx62);
    }

    public void onTimeout(long j) {
        if (compareAndSet(j, Long.MAX_VALUE)) {
            DisposableHelper.dispose(this.upstream);
            this.downstream.onError(new TimeoutException());
        }
    }

    public void onTimeoutError(long j, Throwable th) {
        if (compareAndSet(j, Long.MAX_VALUE)) {
            DisposableHelper.dispose(this.upstream);
            this.downstream.onError(th);
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void startFirstTimeout(C7789OooO0oo oooO0oo) {
        if (oooO0oo != null) {
            ObservableTimeout$TimeoutConsumer observableTimeout$TimeoutConsumer = new ObservableTimeout$TimeoutConsumer(0, this);
            if (this.task.replace(observableTimeout$TimeoutConsumer)) {
                oooO0oo.subscribe(observableTimeout$TimeoutConsumer);
            }
        }
    }
}
