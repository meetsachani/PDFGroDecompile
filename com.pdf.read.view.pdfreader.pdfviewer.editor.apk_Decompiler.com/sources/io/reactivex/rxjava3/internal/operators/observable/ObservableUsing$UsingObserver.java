package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableUsing$UsingObserver<T, D> extends AtomicBoolean implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 5904473792286235046L;
    final C8095cWbN6pumKk disposer;
    final C8081OooO0Oo downstream;
    final boolean eager;
    final D resource;
    C9997Wja3o2vx62 upstream;

    public ObservableUsing$UsingObserver(C8081OooO0Oo oooO0Oo, D d, C8095cWbN6pumKk cwbn6pumkk, boolean z) {
        this.downstream = oooO0Oo;
        this.resource = d;
        this.disposer = cwbn6pumkk;
        this.eager = z;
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
        if (compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                C8252OooO0OO.OooOo00(th);
            }
        }
    }

    public boolean isDisposed() {
        return get();
    }

    public void onComplete() {
        if (this.eager) {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th) {
                    C3607eyd3OXAZgV.Oooo0OO(th);
                    this.downstream.onError(th);
                    return;
                }
            }
            this.downstream.onComplete();
            return;
        }
        this.downstream.onComplete();
        disposeResource();
    }

    public void onError(Throwable th) {
        if (this.eager) {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th2) {
                    C3607eyd3OXAZgV.Oooo0OO(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.downstream.onError(th);
            return;
        }
        this.downstream.onError(th);
        disposeResource();
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
