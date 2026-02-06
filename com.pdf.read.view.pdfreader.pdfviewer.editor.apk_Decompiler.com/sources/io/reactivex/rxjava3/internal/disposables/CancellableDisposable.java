package io.reactivex.rxjava3.internal.disposables;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8093R7N8DF4OVS;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class CancellableDisposable extends AtomicReference<C8093R7N8DF4OVS> implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(C8093R7N8DF4OVS r7n8df4ovs) {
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
