package io.reactivex.rxjava3.subjects;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o0oO.R7N8DF4OVS;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleSubject$SingleDisposable<T> extends AtomicReference<R7N8DF4OVS> implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = -7650903191002190468L;
    final C8083OooO0oO downstream;

    public SingleSubject$SingleDisposable(C8083OooO0oO oooO0oO, R7N8DF4OVS r7n8df4ovs) {
        this.downstream = oooO0oO;
        lazySet(r7n8df4ovs);
    }

    public void dispose() {
        C2371HISPj7KHQ7.OooOo00(getAndSet((Object) null));
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
