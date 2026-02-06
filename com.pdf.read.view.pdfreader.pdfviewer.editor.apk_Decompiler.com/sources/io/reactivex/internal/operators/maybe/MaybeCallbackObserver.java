package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

public final class MaybeCallbackObserver<T> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0, Wja3o2vx62 {
    private static final long serialVersionUID = -6076952298809384986L;
    final C7864HISPj7KHQ7 onComplete;
    final C7869cWbN6pumKk onError;
    final C7869cWbN6pumKk onSuccess;

    public MaybeCallbackObserver(C7869cWbN6pumKk cwbn6pumkk, C7869cWbN6pumKk cwbn6pumkk2, C7864HISPj7KHQ7 hISPj7KHQ7) {
        this.onSuccess = cwbn6pumkk;
        this.onError = cwbn6pumkk2;
        this.onComplete = hISPj7KHQ7;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != C7880Wja3o2vx62.BsUTWEAMAI;
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            DxDJysLV5r.OooOOo(new CompositeException(th, th2));
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(t);
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            DxDJysLV5r.OooOOo(th);
        }
    }
}
