package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0OOO0.C7782OooO00o;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7866R7N8DF4OVS;

final class MaybeCreate$Emitter<T> extends AtomicReference<Wja3o2vx62> implements C7782OooO00o, Wja3o2vx62 {
    private static final long serialVersionUID = -2467358622224974244L;
    final C7783OooO0O0 downstream;

    public MaybeCreate$Emitter(C7783OooO0O0 oooO0O0) {
        this.downstream = oooO0O0;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        Wja3o2vx62 wja3o2vx62;
        Object obj = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (obj != disposableHelper && (wja3o2vx62 = (Wja3o2vx62) getAndSet(disposableHelper)) != disposableHelper) {
            try {
                this.downstream.onComplete();
            } finally {
                if (wja3o2vx62 != null) {
                    wja3o2vx62.dispose();
                }
            }
        }
    }

    public void onError(Throwable th) {
        if (!tryOnError(th)) {
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void onSuccess(T t) {
        Wja3o2vx62 wja3o2vx62;
        Object obj = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (obj != disposableHelper && (wja3o2vx62 = (Wja3o2vx62) getAndSet(disposableHelper)) != disposableHelper) {
            if (t == null) {
                try {
                    this.downstream.onError(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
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

    public void setCancellable(C7866R7N8DF4OVS r7n8df4ovs) {
        setDisposable(new CancellableDisposable(r7n8df4ovs));
    }

    public void setDisposable(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.set(this, wja3o2vx62);
    }

    public String toString() {
        return C3038OoooO.OooO0o(MaybeCreate$Emitter.class.getSimpleName(), "{", super.toString(), "}");
    }

    public boolean tryOnError(Throwable th) {
        Wja3o2vx62 wja3o2vx62;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        Object obj = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (obj == disposableHelper || (wja3o2vx62 = (Wja3o2vx62) getAndSet(disposableHelper)) == disposableHelper) {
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
