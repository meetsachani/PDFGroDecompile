package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0o0OOo.C8118BsUTWEAMAI;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableRefCount$RefConnection extends AtomicReference<C9997Wja3o2vx62> implements Runnable, C8095cWbN6pumKk {
    private static final long serialVersionUID = -4552101107598366241L;
    boolean connected;
    boolean disconnectedEarly;
    final C8118BsUTWEAMAI parent;
    long subscriberCount;
    C9997Wja3o2vx62 timer;

    public ObservableRefCount$RefConnection(C8118BsUTWEAMAI bsUTWEAMAI) {
    }

    public void run() {
        throw null;
    }

    public void accept(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
        throw null;
    }
}
