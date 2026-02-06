package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleUsing$UsingSingleObserver<T, U> extends AtomicReference<Object> implements C8083OooO0oO, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -5331524057054083935L;
    final C8095cWbN6pumKk disposer;
    final C8083OooO0oO downstream;
    final boolean eager;
    C9997Wja3o2vx62 upstream;

    public SingleUsing$UsingSingleObserver(C8083OooO0oO oooO0oO, U u, boolean z, C8095cWbN6pumKk cwbn6pumkk) {
        super(u);
        this.downstream = oooO0oO;
        this.eager = z;
        this.disposer = cwbn6pumkk;
    }

    public void dispose() {
        if (this.eager) {
            disposeResource();
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
            return;
        }
        this.upstream.dispose();
        this.upstream = DisposableHelper.DISPOSED;
        disposeResource();
    }

    public void disposeResource() {
        Object andSet = getAndSet(this);
        if (andSet != this) {
            try {
                this.disposer.accept(andSet);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                C8252OooO0OO.OooOo00(th);
            }
        }
    }

    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    public void onError(Throwable th) {
        this.upstream = DisposableHelper.DISPOSED;
        if (this.eager) {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.disposer.accept(andSet);
                } catch (Throwable th2) {
                    C3607eyd3OXAZgV.Oooo0OO(th2);
                    th = new CompositeException(th, th2);
                }
            } else {
                return;
            }
        }
        this.downstream.onError(th);
        if (!this.eager) {
            disposeResource();
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.upstream = DisposableHelper.DISPOSED;
        if (this.eager) {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.disposer.accept(andSet);
                } catch (Throwable th) {
                    C3607eyd3OXAZgV.Oooo0OO(th);
                    this.downstream.onError(th);
                    return;
                }
            } else {
                return;
            }
        }
        this.downstream.onSuccess(t);
        if (!this.eager) {
            disposeResource();
        }
    }
}
