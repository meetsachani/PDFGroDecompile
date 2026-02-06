package io.reactivex.internal.disposables;

import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7898Wja3o2vx62;

public enum EmptyDisposable implements C7898Wja3o2vx62 {
    INSTANCE,
    NEVER;

    public static void complete(C7781OooO oooO) {
        oooO.onSubscribe(INSTANCE);
        oooO.onComplete();
    }

    public static void error(Throwable th, C7781OooO oooO) {
        oooO.onSubscribe(INSTANCE);
        oooO.onError(th);
    }

    public void clear() {
    }

    public void dispose() {
    }

    public boolean isDisposed() {
        return this == INSTANCE;
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public Object poll() throws Exception {
        return null;
    }

    public int requestFusion(int i) {
        return i & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(C7783OooO0O0 oooO0O0) {
        oooO0O0.onSubscribe(INSTANCE);
        oooO0O0.onComplete();
    }

    public static void error(Throwable th, C7801Wja3o2vx62 wja3o2vx62) {
        wja3o2vx62.onSubscribe(INSTANCE);
        wja3o2vx62.onError(th);
    }

    public static void complete(C7801Wja3o2vx62 wja3o2vx62) {
        wja3o2vx62.onSubscribe(INSTANCE);
        wja3o2vx62.onComplete();
    }

    public static void error(Throwable th, C7796OooOOOo oooOOOo) {
        oooOOOo.onSubscribe(INSTANCE);
        oooOOOo.onError(th);
    }

    public static void error(Throwable th, C7783OooO0O0 oooO0O0) {
        oooO0O0.onSubscribe(INSTANCE);
        oooO0O0.onError(th);
    }
}
