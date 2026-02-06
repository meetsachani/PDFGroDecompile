package io.reactivex.rxjava3.internal.operators.completable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class CompletableAndThenCompletable$SourceObserver extends AtomicReference<C9997Wja3o2vx62> implements C8080HISPj7KHQ7, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -4101678820158072998L;
    final C8080HISPj7KHQ7 actualObserver;
    final Wja3o2vx62 next;

    public CompletableAndThenCompletable$SourceObserver(C8080HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62 wja3o2vx62) {
        this.actualObserver = hISPj7KHQ7;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        throw null;
    }

    public void onError(Throwable th) {
        this.actualObserver.onError(th);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.actualObserver.onSubscribe(this);
        }
    }
}
