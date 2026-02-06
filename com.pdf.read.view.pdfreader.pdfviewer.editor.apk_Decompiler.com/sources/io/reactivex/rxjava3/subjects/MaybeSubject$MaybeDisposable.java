package io.reactivex.rxjava3.subjects;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0oO.C8152eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeSubject$MaybeDisposable<T> extends AtomicReference<C8152eyd3OXAZgV> implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = -7650903191002190468L;
    final cWbN6pumKk downstream;

    public MaybeSubject$MaybeDisposable(cWbN6pumKk cwbn6pumkk, C8152eyd3OXAZgV eyd3oxazgv) {
        this.downstream = cwbn6pumkk;
        lazySet(eyd3oxazgv);
    }

    public void dispose() {
        C2371HISPj7KHQ7.OooOo00(getAndSet((Object) null));
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
