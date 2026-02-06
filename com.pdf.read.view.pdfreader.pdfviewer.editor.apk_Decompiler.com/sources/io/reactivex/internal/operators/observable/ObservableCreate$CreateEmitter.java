package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7788OooO0oO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7866R7N8DF4OVS;

final class ObservableCreate$CreateEmitter<T> extends AtomicReference<Wja3o2vx62> implements C7788OooO0oO, Wja3o2vx62 {
    private static final long serialVersionUID = -3434801548987643227L;
    final C7781OooO observer;

    public ObservableCreate$CreateEmitter(C7781OooO oooO) {
        this.observer = oooO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        if (!isDisposed()) {
            try {
                this.observer.onComplete();
            } finally {
                dispose();
            }
        }
    }

    public void onError(Throwable th) {
        if (!tryOnError(th)) {
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void onNext(T t) {
        if (t == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        } else if (!isDisposed()) {
            this.observer.onNext(t);
        }
    }

    public C7788OooO0oO serialize() {
        return new ObservableCreate$SerializedEmitter(this);
    }

    public void setCancellable(C7866R7N8DF4OVS r7n8df4ovs) {
        setDisposable(new CancellableDisposable(r7n8df4ovs));
    }

    public void setDisposable(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.set(this, wja3o2vx62);
    }

    public String toString() {
        return C3038OoooO.OooO0o(ObservableCreate$CreateEmitter.class.getSimpleName(), "{", super.toString(), "}");
    }

    /* JADX INFO: finally extract failed */
    public boolean tryOnError(Throwable th) {
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        if (isDisposed()) {
            return false;
        }
        try {
            this.observer.onError(th);
            dispose();
            return true;
        } catch (Throwable th2) {
            dispose();
            throw th2;
        }
    }
}
