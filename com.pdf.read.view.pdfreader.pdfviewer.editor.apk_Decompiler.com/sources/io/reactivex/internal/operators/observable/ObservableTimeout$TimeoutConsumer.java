package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoO0.C7949OooO0o;

final class ObservableTimeout$TimeoutConsumer extends AtomicReference<Wja3o2vx62> implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = 8708641127342403073L;
    final long idx;
    final C7949OooO0o parent;

    public ObservableTimeout$TimeoutConsumer(long j, C7949OooO0o oooO0o) {
        this.idx = j;
        this.parent = oooO0o;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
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
        DxDJysLV5r.OooOOo(th);
    }

    public void onNext(Object obj) {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (wja3o2vx62 != disposableHelper) {
            wja3o2vx62.dispose();
            lazySet(disposableHelper);
            this.parent.onTimeout(this.idx);
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
