package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0OOo.C8124R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableTimeout$TimeoutConsumer extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 8708641127342403073L;
    final long idx;
    final C8124R7N8DF4OVS parent;

    public ObservableTimeout$TimeoutConsumer(long j, C8124R7N8DF4OVS r7n8df4ovs) {
        this.idx = j;
        this.parent = r7n8df4ovs;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        Object obj = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (obj != disposableHelper) {
            lazySet(disposableHelper);
            this.parent.onTimeout(this.idx);
        }
    }

    public void onError(Throwable th) {
        Object obj = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (obj != disposableHelper) {
            lazySet(disposableHelper);
            this.parent.onTimeoutError(this.idx, th);
            return;
        }
        C8252OooO0OO.OooOo00(th);
    }

    public void onNext(Object obj) {
        C9997Wja3o2vx62 wja3o2vx62 = (C9997Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 != disposableHelper) {
            wja3o2vx62.dispose();
            lazySet(disposableHelper);
            this.parent.onTimeout(this.idx);
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
