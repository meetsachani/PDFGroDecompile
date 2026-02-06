package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.C8084OooO0oo;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleDelayWithPublisher$OtherSubscriber<T, U> extends AtomicReference<C9997Wja3o2vx62> implements R7N8DF4OVS, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -8565274649390031272L;
    boolean done;
    final C8083OooO0oO downstream;
    final C8084OooO0oo source;
    DxDJysLV5r upstream;

    public SingleDelayWithPublisher$OtherSubscriber(C8083OooO0oO oooO0oO, C8084OooO0oo oooO0oo) {
        this.downstream = oooO0oO;
    }

    public void dispose() {
        this.upstream.cancel();
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            throw null;
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        this.done = true;
        this.downstream.onError(th);
    }

    public void onNext(U u) {
        this.upstream.cancel();
        onComplete();
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }
}
