package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.HISPj7KHQ7;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7797OooOOo0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class SingleTimeout$TimeoutMainObserver<T> extends AtomicReference<Wja3o2vx62> implements C7796OooOOOo, Runnable, Wja3o2vx62 {
    private static final long serialVersionUID = 37497744973048446L;
    final C7796OooOOOo downstream;
    final TimeoutFallbackObserver<T> fallback;
    C7797OooOOo0 other;
    final AtomicReference<Wja3o2vx62> task = new AtomicReference<>();
    final long timeout;
    final TimeUnit unit;

    public static final class TimeoutFallbackObserver<T> extends AtomicReference<Wja3o2vx62> implements C7796OooOOOo {
        private static final long serialVersionUID = 2071387740092105509L;
        final C7796OooOOOo downstream;

        public TimeoutFallbackObserver(C7796OooOOOo oooOOOo) {
            this.downstream = oooOOOo;
        }

        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }

        public void onSuccess(T t) {
            this.downstream.onSuccess(t);
        }
    }

    public SingleTimeout$TimeoutMainObserver(C7796OooOOOo oooOOOo, C7797OooOOo0 oooOOo0, long j, TimeUnit timeUnit) {
        this.downstream = oooOOOo;
        this.other = oooOOo0;
        this.timeout = j;
        this.unit = timeUnit;
        if (oooOOo0 != null) {
            this.fallback = new TimeoutFallbackObserver<>(oooOOOo);
        } else {
            this.fallback = null;
        }
    }

    public void dispose() {
        DisposableHelper.dispose(this);
        DisposableHelper.dispose(this.task);
        TimeoutFallbackObserver<T> timeoutFallbackObserver = this.fallback;
        if (timeoutFallbackObserver != null) {
            DisposableHelper.dispose(timeoutFallbackObserver);
        }
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onError(Throwable th) {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 == disposableHelper || !compareAndSet(wja3o2vx62, disposableHelper)) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        DisposableHelper.dispose(this.task);
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 != disposableHelper && compareAndSet(wja3o2vx62, disposableHelper)) {
            DisposableHelper.dispose(this.task);
            this.downstream.onSuccess(t);
        }
    }

    public void run() {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 != disposableHelper && compareAndSet(wja3o2vx62, disposableHelper)) {
            if (wja3o2vx62 != null) {
                wja3o2vx62.dispose();
            }
            C7797OooOOo0 oooOOo0 = this.other;
            if (oooOOo0 == null) {
                this.downstream.onError(new TimeoutException(HISPj7KHQ7.eyd3OXAZgV(this.timeout, this.unit)));
                return;
            }
            this.other = null;
            ((C7795OooOOOO) oooOOo0).HISPj7KHQ7(this.fallback);
        }
    }
}
