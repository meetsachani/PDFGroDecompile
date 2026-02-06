package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o0O00.C8093R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleCreate$Emitter<T> extends AtomicReference<C9997Wja3o2vx62> implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = -2467358622224974244L;
    final C8083OooO0oO downstream;

    public SingleCreate$Emitter(C8083OooO0oO oooO0oO) {
        this.downstream = oooO0oO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onError(Throwable th) {
        if (!tryOnError(th)) {
            C8252OooO0OO.OooOo00(th);
        }
    }

    public void onSuccess(T t) {
        C9997Wja3o2vx62 wja3o2vx62;
        Object obj = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (obj != disposableHelper && (wja3o2vx62 = (C9997Wja3o2vx62) getAndSet(disposableHelper)) != disposableHelper) {
            if (t == null) {
                try {
                    this.downstream.onError(HISPj7KHQ7.Wja3o2vx62("onSuccess called with a null value."));
                } finally {
                    if (wja3o2vx62 != null) {
                        wja3o2vx62.dispose();
                    }
                }
            } else {
                this.downstream.onSuccess(t);
            }
        }
    }

    public void setCancellable(C8093R7N8DF4OVS r7n8df4ovs) {
        setDisposable(new CancellableDisposable(r7n8df4ovs));
    }

    public void setDisposable(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.set(this, wja3o2vx62);
    }

    public String toString() {
        return C3038OoooO.OooO0o(SingleCreate$Emitter.class.getSimpleName(), "{", super.toString(), "}");
    }

    public boolean tryOnError(Throwable th) {
        C9997Wja3o2vx62 wja3o2vx62;
        if (th == null) {
            th = HISPj7KHQ7.Wja3o2vx62("onError called with a null Throwable.");
        }
        Object obj = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (obj == disposableHelper || (wja3o2vx62 = (C9997Wja3o2vx62) getAndSet(disposableHelper)) == disposableHelper) {
            return false;
        }
        try {
            this.downstream.onError(th);
        } finally {
            if (wja3o2vx62 != null) {
                wja3o2vx62.dispose();
            }
        }
    }
}
