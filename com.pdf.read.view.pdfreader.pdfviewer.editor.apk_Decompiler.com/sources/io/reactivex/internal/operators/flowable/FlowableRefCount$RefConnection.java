package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0Oo0o0.OooOOO0;

final class FlowableRefCount$RefConnection extends AtomicReference<Wja3o2vx62> implements Runnable, C7869cWbN6pumKk {
    private static final long serialVersionUID = -4552101107598366241L;
    boolean connected;
    boolean disconnectedEarly;
    final OooOOO0 parent;
    long subscriberCount;
    Wja3o2vx62 timer;

    public FlowableRefCount$RefConnection(OooOOO0 oooOOO0) {
    }

    public void run() {
        throw null;
    }

    public void accept(Wja3o2vx62 wja3o2vx62) throws Exception {
        DisposableHelper.replace(this, wja3o2vx62);
        throw null;
    }
}
