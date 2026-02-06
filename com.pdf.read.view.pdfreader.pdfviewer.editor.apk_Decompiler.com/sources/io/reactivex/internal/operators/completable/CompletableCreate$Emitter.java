package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7866R7N8DF4OVS;

final class CompletableCreate$Emitter extends AtomicReference<Wja3o2vx62> implements Wja3o2vx62 {
    private static final long serialVersionUID = -2467358622224974244L;
    final C7801Wja3o2vx62 downstream;

    public CompletableCreate$Emitter(C7801Wja3o2vx62 wja3o2vx62) {
        this.downstream = wja3o2vx62;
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

    public void setCancellable(C7866R7N8DF4OVS r7n8df4ovs) {
        setDisposable(new CancellableDisposable(r7n8df4ovs));
    }

    public void setDisposable(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.set(this, wja3o2vx62);
    }

    public String toString() {
        return C3038OoooO.OooO0o(CompletableCreate$Emitter.class.getSimpleName(), "{", super.toString(), "}");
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
