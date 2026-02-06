package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8139Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableFlatMap$InnerObserver<T, U> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo {
    private static final long serialVersionUID = -4606175640614850599L;
    volatile boolean done;
    int fusionMode;
    final long id;
    final ObservableFlatMap$MergeObserver<T, U> parent;
    volatile C8138R7N8DF4OVS queue;

    public ObservableFlatMap$InnerObserver(ObservableFlatMap$MergeObserver<T, U> observableFlatMap$MergeObserver, long j) {
        this.id = j;
        this.parent = observableFlatMap$MergeObserver;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public void onComplete() {
        this.done = true;
        this.parent.drain();
    }

    public void onError(Throwable th) {
        if (this.parent.errors.tryAddThrowableOrReport(th)) {
            ObservableFlatMap$MergeObserver<T, U> observableFlatMap$MergeObserver = this.parent;
            if (!observableFlatMap$MergeObserver.delayErrors) {
                observableFlatMap$MergeObserver.disposeAll();
            }
            this.done = true;
            this.parent.drain();
        }
    }

    public void onNext(U u) {
        if (this.fusionMode == 0) {
            this.parent.tryEmit(u, this);
        } else {
            this.parent.drain();
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62) && (wja3o2vx62 instanceof C8139Wja3o2vx62)) {
            C8139Wja3o2vx62 wja3o2vx622 = (C8139Wja3o2vx62) wja3o2vx62;
            int requestFusion = wja3o2vx622.requestFusion(7);
            if (requestFusion == 1) {
                this.fusionMode = requestFusion;
                this.queue = wja3o2vx622;
                this.done = true;
                this.parent.drain();
            } else if (requestFusion == 2) {
                this.fusionMode = requestFusion;
                this.queue = wja3o2vx622;
            }
        }
    }
}
