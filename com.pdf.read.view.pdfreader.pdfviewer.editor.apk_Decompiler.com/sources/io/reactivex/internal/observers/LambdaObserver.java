package io.reactivex.internal.observers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

public final class LambdaObserver<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -7251123623727029452L;
    final C7864HISPj7KHQ7 onComplete;
    final C7869cWbN6pumKk onError;
    final C7869cWbN6pumKk onNext;
    final C7869cWbN6pumKk onSubscribe;

    public LambdaObserver(C7869cWbN6pumKk cwbn6pumkk, C7869cWbN6pumKk cwbn6pumkk2, C7864HISPj7KHQ7 hISPj7KHQ7, C7869cWbN6pumKk cwbn6pumkk3) {
        this.onNext = cwbn6pumkk;
        this.onError = cwbn6pumkk2;
        this.onComplete = hISPj7KHQ7;
        this.onSubscribe = cwbn6pumkk3;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != C7880Wja3o2vx62.BsUTWEAMAI;
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    public void onComplete() {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                DxDJysLV5r.OooOOo(th);
            }
        }
    }

    public void onError(Throwable th) {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                DxDJysLV5r.OooOoo0(th2);
                DxDJysLV5r.OooOOo(new CompositeException(th, th2));
            }
        } else {
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void onNext(T t) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                ((Wja3o2vx62) get()).dispose();
                onError(th);
            }
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                wja3o2vx62.dispose();
                onError(th);
            }
        }
    }
}
