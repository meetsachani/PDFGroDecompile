package io.reactivex.subjects;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0o0ooO.C8168SJowARcXwM;

final class SingleSubject$SingleDisposable<T> extends AtomicReference<C8168SJowARcXwM> implements Wja3o2vx62 {
    private static final long serialVersionUID = -7650903191002190468L;
    final C7796OooOOOo downstream;

    public SingleSubject$SingleDisposable(C7796OooOOOo oooOOOo, C8168SJowARcXwM sJowARcXwM) {
        this.downstream = oooOOOo;
        lazySet(sJowARcXwM);
    }

    public void dispose() {
        C2371HISPj7KHQ7.OooOo00(getAndSet((Object) null));
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
