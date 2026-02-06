package io.reactivex.rxjava3.subjects;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o0oO.C8151Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class CompletableSubject$CompletableDisposable extends AtomicReference<C8151Wja3o2vx62> implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = -7650903191002190468L;
    final C8080HISPj7KHQ7 downstream;

    public CompletableSubject$CompletableDisposable(C8080HISPj7KHQ7 hISPj7KHQ7, C8151Wja3o2vx62 wja3o2vx62) {
        this.downstream = hISPj7KHQ7;
        lazySet(wja3o2vx62);
    }

    public void dispose() {
        C2371HISPj7KHQ7.OooOo00(getAndSet((Object) null));
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
