package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0o0OO0.C8114cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableRefCount$RefConnection extends AtomicReference<C9997Wja3o2vx62> implements Runnable, C8095cWbN6pumKk {
    private static final long serialVersionUID = -4552101107598366241L;
    boolean connected;
    boolean disconnectedEarly;
    final C8114cWbN6pumKk parent;
    long subscriberCount;
    C9997Wja3o2vx62 timer;

    public FlowableRefCount$RefConnection(C8114cWbN6pumKk cwbn6pumkk) {
    }

    public void run() {
        throw null;
    }

    public void accept(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
        throw null;
    }
}
