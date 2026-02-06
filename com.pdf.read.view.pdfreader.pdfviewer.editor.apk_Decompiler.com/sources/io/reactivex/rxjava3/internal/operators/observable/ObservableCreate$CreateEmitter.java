package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0O0;
import oOOO0O0O.oO0o0O00.C8093R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableCreate$CreateEmitter<T> extends AtomicReference<C9997Wja3o2vx62> implements OooO0O0, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -3434801548987643227L;
    final C8081OooO0Oo observer;

    public ObservableCreate$CreateEmitter(C8081OooO0Oo oooO0Oo) {
        this.observer = oooO0Oo;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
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
            C8252OooO0OO.OooOo00(th);
        }
    }

    public void onNext(T t) {
        if (t == null) {
            onError(HISPj7KHQ7.Wja3o2vx62("onNext called with a null value."));
        } else if (!isDisposed()) {
            this.observer.onNext(t);
        }
    }

    public OooO0O0 serialize() {
        return new ObservableCreate$SerializedEmitter(this);
    }

    public void setCancellable(C8093R7N8DF4OVS r7n8df4ovs) {
        setDisposable(new CancellableDisposable(r7n8df4ovs));
    }

    public void setDisposable(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.set(this, wja3o2vx62);
    }

    public String toString() {
        return C3038OoooO.OooO0o(ObservableCreate$CreateEmitter.class.getSimpleName(), "{", super.toString(), "}");
    }

    /* JADX INFO: finally extract failed */
    public boolean tryOnError(Throwable th) {
        if (th == null) {
            th = HISPj7KHQ7.Wja3o2vx62("onError called with a null Throwable.");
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
