package io.reactivex.subjects;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0o0ooO.C8163BsUTWEAMAI;

final class MaybeSubject$MaybeDisposable<T> extends AtomicReference<C8163BsUTWEAMAI> implements Wja3o2vx62 {
    private static final long serialVersionUID = -7650903191002190468L;
    final C7783OooO0O0 downstream;

    public MaybeSubject$MaybeDisposable(C7783OooO0O0 oooO0O0, C8163BsUTWEAMAI bsUTWEAMAI) {
        this.downstream = oooO0O0;
        lazySet(bsUTWEAMAI);
    }

    public void dispose() {
        C2371HISPj7KHQ7.OooOo00(getAndSet((Object) null));
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
