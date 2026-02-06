package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;

final class ObservableUsing$UsingObserver<T, D> extends AtomicBoolean implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = 5904473792286235046L;
    final C7869cWbN6pumKk disposer;
    final C7781OooO downstream;
    final boolean eager;
    final D resource;
    Wja3o2vx62 upstream;

    public ObservableUsing$UsingObserver(C7781OooO oooO, D d, C7869cWbN6pumKk cwbn6pumkk, boolean z) {
        this.downstream = oooO;
        this.resource = d;
        this.disposer = cwbn6pumkk;
        this.eager = z;
    }

    public void dispose() {
        disposeAfter();
        this.upstream.dispose();
    }

    public void disposeAfter() {
        if (compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                DxDJysLV5r.OooOOo(th);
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
                    DxDJysLV5r.OooOoo0(th);
                    this.downstream.onError(th);
                    return;
                }
            }
            this.upstream.dispose();
            this.downstream.onComplete();
            return;
        }
        this.downstream.onComplete();
        this.upstream.dispose();
        disposeAfter();
    }

    public void onError(Throwable th) {
        if (this.eager) {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th2) {
                    DxDJysLV5r.OooOoo0(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.upstream.dispose();
            this.downstream.onError(th);
            return;
        }
        this.downstream.onError(th);
        this.upstream.dispose();
        disposeAfter();
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
