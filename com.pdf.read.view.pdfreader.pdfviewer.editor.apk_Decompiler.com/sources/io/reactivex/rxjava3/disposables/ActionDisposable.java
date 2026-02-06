package io.reactivex.rxjava3.disposables;

import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8092HISPj7KHQ7;

final class ActionDisposable extends ReferenceDisposable<C8092HISPj7KHQ7> {
    private static final long serialVersionUID = -8219729196779211169L;

    public ActionDisposable(C8092HISPj7KHQ7 hISPj7KHQ7) {
        super(hISPj7KHQ7);
    }

    public String toString() {
        return "ActionDisposable(disposed=" + isDisposed() + ", " + get() + ")";
    }

    public void onDisposed(C8092HISPj7KHQ7 hISPj7KHQ7) {
        try {
            hISPj7KHQ7.getClass();
        } catch (Throwable th) {
            throw HISPj7KHQ7.BsUTWEAMAI(th);
        }
    }
}
