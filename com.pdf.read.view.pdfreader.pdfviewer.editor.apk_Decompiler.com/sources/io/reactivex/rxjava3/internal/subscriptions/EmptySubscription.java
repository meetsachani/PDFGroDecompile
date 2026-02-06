package io.reactivex.rxjava3.internal.subscriptions;

import oOOO0O0O.oO0o0o0.C8136DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public enum EmptySubscription implements C8136DxDJysLV5r {
    INSTANCE;

    public static void complete(eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.onSubscribe(INSTANCE);
        eyd3oxazgv.onComplete();
    }

    public static void error(Throwable th, eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.onSubscribe(INSTANCE);
        eyd3oxazgv.onError(th);
    }

    public void cancel() {
    }

    public void clear() {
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

    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    public int requestFusion(int i) {
        return i & 2;
    }

    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
