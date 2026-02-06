package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0OoO0.C7948OooO0Oo;

final class ObservableRefCount$RefConnection extends AtomicReference<Wja3o2vx62> implements Runnable, C7869cWbN6pumKk {
    private static final long serialVersionUID = -4552101107598366241L;
    boolean connected;
    boolean disconnectedEarly;
    final C7948OooO0Oo parent;
    long subscriberCount;
    Wja3o2vx62 timer;

    public ObservableRefCount$RefConnection(C7948OooO0Oo oooO0Oo) {
    }

    public void run() {
        throw null;
    }

    public void accept(Wja3o2vx62 wja3o2vx62) throws Exception {
        DisposableHelper.replace(this, wja3o2vx62);
        throw null;
    }
}
