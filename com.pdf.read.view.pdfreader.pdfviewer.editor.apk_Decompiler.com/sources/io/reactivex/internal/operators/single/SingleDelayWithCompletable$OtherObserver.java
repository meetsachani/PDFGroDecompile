package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7797OooOOo0;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class SingleDelayWithCompletable$OtherObserver<T> extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62, Wja3o2vx62 {
    private static final long serialVersionUID = -8565274649390031272L;
    final C7796OooOOOo downstream;
    final C7797OooOOo0 source;

    public SingleDelayWithCompletable$OtherObserver(C7796OooOOOo oooOOOo, C7797OooOOo0 oooOOo0) {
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
        ((C7795OooOOOO) this.source).HISPj7KHQ7(new oOOO0O0O.oO0Oo0.Wja3o2vx62(this, this.downstream, 0));
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }
}
