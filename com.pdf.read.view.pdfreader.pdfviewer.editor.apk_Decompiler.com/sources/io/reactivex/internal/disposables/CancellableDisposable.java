package io.reactivex.internal.disposables;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7866R7N8DF4OVS;

public final class CancellableDisposable extends AtomicReference<C7866R7N8DF4OVS> implements Wja3o2vx62 {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(C7866R7N8DF4OVS r7n8df4ovs) {
        super(r7n8df4ovs);
    }

    public void dispose() {
        if (get() != null) {
            C2371HISPj7KHQ7.OooOo00(getAndSet((Object) null));
        }
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
