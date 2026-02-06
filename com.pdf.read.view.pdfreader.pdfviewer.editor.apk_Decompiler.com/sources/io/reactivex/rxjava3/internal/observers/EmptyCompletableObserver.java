package io.reactivex.rxjava3.internal.observers;

import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class EmptyCompletableObserver extends AtomicReference<C9997Wja3o2vx62> implements C8080HISPj7KHQ7, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -7545121636549663526L;

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return false;
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    public void onComplete() {
        lazySet(DisposableHelper.DISPOSED);
    }

    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        C8252OooO0OO.OooOo00(new OnErrorNotImplementedException(th));
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
