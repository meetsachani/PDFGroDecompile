package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoO0.C7949OooO0o;
import oOOO0O0O.oO0OoO0.C7951OooO0oO;

final class ObservableTimeout$TimeoutFallbackObserver<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO, Wja3o2vx62, C7949OooO0o {
    private static final long serialVersionUID = -7508389464265974549L;
    final C7781OooO downstream;
    C7789OooO0oo fallback;
    final AtomicLong index;
    final C7867SJowARcXwM itemTimeoutIndicator;
    final SequentialDisposable task = new SequentialDisposable();
    final AtomicReference<Wja3o2vx62> upstream;

    public ObservableTimeout$TimeoutFallbackObserver(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM, C7789OooO0oo oooO0oo) {
        this.downstream = oooO;
        this.itemTimeoutIndicator = sJowARcXwM;
        this.fallback = oooO0oo;
        this.index = new AtomicLong();
        this.upstream = new AtomicReference<>();
    }

    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
        this.task.dispose();
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
            this.task.dispose();
        }
    }

    public void onError(Throwable th) {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onError(th);
            this.task.dispose();
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        long j = this.index.get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (this.index.compareAndSet(j, j2)) {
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
                    this.index.getAndSet(Long.MAX_VALUE);
                    this.downstream.onError(th);
                }
            }
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.upstream, wja3o2vx62);
    }

    public void onTimeout(long j) {
        if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
            DisposableHelper.dispose(this.upstream);
            C7789OooO0oo oooO0oo = this.fallback;
            this.fallback = null;
            oooO0oo.subscribe(new C7951OooO0oO(this.downstream, this));
        }
    }

    public void onTimeoutError(long j, Throwable th) {
        if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
            DisposableHelper.dispose(this);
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
