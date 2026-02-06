package io.reactivex.subjects;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0o0ooO.C8164DxDJysLV5r;

final class CompletableSubject$CompletableDisposable extends AtomicReference<C8164DxDJysLV5r> implements Wja3o2vx62 {
    private static final long serialVersionUID = -7650903191002190468L;
    final C7801Wja3o2vx62 downstream;

    public CompletableSubject$CompletableDisposable(C7801Wja3o2vx62 wja3o2vx62, C8164DxDJysLV5r dxDJysLV5r) {
        this.downstream = wja3o2vx62;
        lazySet(dxDJysLV5r);
    }

    public void dispose() {
        C2371HISPj7KHQ7.OooOo00(getAndSet((Object) null));
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
