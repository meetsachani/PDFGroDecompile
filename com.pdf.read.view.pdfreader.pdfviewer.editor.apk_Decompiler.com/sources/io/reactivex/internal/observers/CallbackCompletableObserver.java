package io.reactivex.internal.observers;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;

public final class CallbackCompletableObserver extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62, Wja3o2vx62, C7869cWbN6pumKk {
    private static final long serialVersionUID = -4361286194466301354L;
    final C7864HISPj7KHQ7 onComplete;
    final C7869cWbN6pumKk onError;

    public CallbackCompletableObserver(C7864HISPj7KHQ7 hISPj7KHQ7) {
        this.onError = this;
        this.onComplete = hISPj7KHQ7;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != this;
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    public void onComplete() {
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            DxDJysLV5r.OooOOo(th);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    public void onError(Throwable th) {
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            DxDJysLV5r.OooOOo(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void accept(Throwable th) {
        DxDJysLV5r.OooOOo(new OnErrorNotImplementedException(th));
    }

    public CallbackCompletableObserver(C7869cWbN6pumKk cwbn6pumkk, C7864HISPj7KHQ7 hISPj7KHQ7) {
        this.onError = cwbn6pumkk;
        this.onComplete = hISPj7KHQ7;
    }
}
