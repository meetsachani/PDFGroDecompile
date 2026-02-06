package io.reactivex.disposables;

import io.reactivex.internal.util.HISPj7KHQ7;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;

final class ActionDisposable extends ReferenceDisposable<C7864HISPj7KHQ7> {
    private static final long serialVersionUID = -8219729196779211169L;

    public ActionDisposable(C7864HISPj7KHQ7 hISPj7KHQ7) {
        super(hISPj7KHQ7);
    }

    public void onDisposed(C7864HISPj7KHQ7 hISPj7KHQ7) {
        try {
            hISPj7KHQ7.run();
        } catch (Throwable th) {
            throw HISPj7KHQ7.DxDJysLV5r(th);
        }
    }
}
