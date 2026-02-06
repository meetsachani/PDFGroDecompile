package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7797OooOOo0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class SingleDelayWithObservable$OtherSubscriber<T, U> extends AtomicReference<Wja3o2vx62> implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -8565274649390031272L;
    boolean done;
    final C7796OooOOOo downstream;
    final C7797OooOOo0 source;

    public SingleDelayWithObservable$OtherSubscriber(C7796OooOOOo oooOOOo, C7797OooOOo0 oooOOo0) {
        this.downstream = oooOOOo;
        this.source = oooOOo0;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            ((C7795OooOOOO) this.source).HISPj7KHQ7(new oOOO0O0O.oO0Oo0.Wja3o2vx62(this, this.downstream, 0));
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.done = true;
        this.downstream.onError(th);
    }

    public void onNext(U u) {
        ((Wja3o2vx62) get()).dispose();
        onComplete();
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.set(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }
}
