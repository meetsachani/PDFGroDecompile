package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

public final class eyd3OXAZgV implements C7783OooO0O0 {
    public final /* synthetic */ AtomicReference o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ eyd3OXAZgV(AtomicReference atomicReference, int i) {
        this.o0000OO0 = i;
        this.o0000OO = atomicReference;
    }

    public final void onComplete() {
        switch (this.o0000OO0) {
            case 0:
                ((MaybeFlatMapNotification$FlatMapMaybeObserver) this.o0000OO).downstream.onComplete();
                return;
            default:
                ((MaybeFlatten$FlatMapMaybeObserver) this.o0000OO).downstream.onComplete();
                return;
        }
    }

    public final void onError(Throwable th) {
        switch (this.o0000OO0) {
            case 0:
                ((MaybeFlatMapNotification$FlatMapMaybeObserver) this.o0000OO).downstream.onError(th);
                return;
            default:
                ((MaybeFlatten$FlatMapMaybeObserver) this.o0000OO).downstream.onError(th);
                return;
        }
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        switch (this.o0000OO0) {
            case 0:
                DisposableHelper.setOnce((MaybeFlatMapNotification$FlatMapMaybeObserver) this.o0000OO, wja3o2vx62);
                return;
            default:
                DisposableHelper.setOnce((MaybeFlatten$FlatMapMaybeObserver) this.o0000OO, wja3o2vx62);
                return;
        }
    }

    public final void onSuccess(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                ((MaybeFlatMapNotification$FlatMapMaybeObserver) this.o0000OO).downstream.onSuccess(obj);
                return;
            default:
                ((MaybeFlatten$FlatMapMaybeObserver) this.o0000OO).downstream.onSuccess(obj);
                return;
        }
    }
}
