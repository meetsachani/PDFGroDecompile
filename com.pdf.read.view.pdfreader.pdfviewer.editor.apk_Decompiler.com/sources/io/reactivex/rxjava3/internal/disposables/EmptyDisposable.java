package io.reactivex.rxjava3.internal.disposables;

import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0o0.C8139Wja3o2vx62;

public enum EmptyDisposable implements C8139Wja3o2vx62 {
    INSTANCE,
    NEVER;

    public static void complete(C8081OooO0Oo oooO0Oo) {
        oooO0Oo.onSubscribe(INSTANCE);
        oooO0Oo.onComplete();
    }

    public static void error(Throwable th, C8081OooO0Oo oooO0Oo) {
        oooO0Oo.onSubscribe(INSTANCE);
        oooO0Oo.onError(th);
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

    public Object poll() {
        return null;
    }

    public int requestFusion(int i) {
        return i & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(cWbN6pumKk cwbn6pumkk) {
        cwbn6pumkk.onSubscribe(INSTANCE);
        cwbn6pumkk.onComplete();
    }

    public static void error(Throwable th, C8080HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.onSubscribe(INSTANCE);
        hISPj7KHQ7.onError(th);
    }

    public static void complete(C8080HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.onSubscribe(INSTANCE);
        hISPj7KHQ7.onComplete();
    }

    public static void error(Throwable th, C8083OooO0oO oooO0oO) {
        oooO0oO.onSubscribe(INSTANCE);
        oooO0oO.onError(th);
    }

    public static void error(Throwable th, cWbN6pumKk cwbn6pumkk) {
        cwbn6pumkk.onSubscribe(INSTANCE);
        cwbn6pumkk.onError(th);
    }
}
