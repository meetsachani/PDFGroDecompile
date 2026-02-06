package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.C8084OooO0oo;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleTimeout$TimeoutMainObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8083OooO0oO, Runnable, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 37497744973048446L;
    final C8083OooO0oO downstream;
    final TimeoutFallbackObserver<T> fallback;
    C8084OooO0oo other;
    final AtomicReference<C9997Wja3o2vx62> task = new AtomicReference<>();
    final long timeout;
    final TimeUnit unit;

    public static final class TimeoutFallbackObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8083OooO0oO {
        private static final long serialVersionUID = 2071387740092105509L;
        final C8083OooO0oO downstream;

        public TimeoutFallbackObserver(C8083OooO0oO oooO0oO) {
            this.downstream = oooO0oO;
        }

        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }

        public void onSuccess(T t) {
            this.downstream.onSuccess(t);
        }
    }

    public SingleTimeout$TimeoutMainObserver(C8083OooO0oO oooO0oO, C8084OooO0oo oooO0oo, long j, TimeUnit timeUnit) {
        this.downstream = oooO0oO;
        this.timeout = j;
        this.unit = timeUnit;
        if (oooO0oo != null) {
            this.fallback = new TimeoutFallbackObserver<>(oooO0oO);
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
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onError(Throwable th) {
        C9997Wja3o2vx62 wja3o2vx62 = (C9997Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 == disposableHelper || !compareAndSet(wja3o2vx62, disposableHelper)) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        DisposableHelper.dispose(this.task);
        this.downstream.onError(th);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        C9997Wja3o2vx62 wja3o2vx62 = (C9997Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 != disposableHelper && compareAndSet(wja3o2vx62, disposableHelper)) {
            DisposableHelper.dispose(this.task);
            this.downstream.onSuccess(t);
        }
    }

    public void run() {
        C9997Wja3o2vx62 wja3o2vx62 = (C9997Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 != disposableHelper && compareAndSet(wja3o2vx62, disposableHelper)) {
            if (wja3o2vx62 != null) {
                wja3o2vx62.dispose();
            }
            this.downstream.onError(new TimeoutException(HISPj7KHQ7.DxDJysLV5r(this.timeout, this.unit)));
        }
    }
}
