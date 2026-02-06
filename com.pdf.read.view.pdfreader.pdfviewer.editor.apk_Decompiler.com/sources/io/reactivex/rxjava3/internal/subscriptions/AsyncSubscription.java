package io.reactivex.rxjava3.internal.subscriptions;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class AsyncSubscription extends AtomicLong implements DxDJysLV5r, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 7028635084060361255L;
    final AtomicReference<DxDJysLV5r> actual;
    final AtomicReference<C9997Wja3o2vx62> resource;

    public AsyncSubscription() {
        this.resource = new AtomicReference<>();
        this.actual = new AtomicReference<>();
    }

    public void cancel() {
        dispose();
    }

    public void dispose() {
        SubscriptionHelper.cancel(this.actual);
        DisposableHelper.dispose(this.resource);
    }

    public boolean isDisposed() {
        return this.actual.get() == SubscriptionHelper.CANCELLED;
    }

    public boolean replaceResource(C9997Wja3o2vx62 wja3o2vx62) {
        return DisposableHelper.replace(this.resource, wja3o2vx62);
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.actual, this, j);
    }

    public boolean setResource(C9997Wja3o2vx62 wja3o2vx62) {
        return DisposableHelper.set(this.resource, wja3o2vx62);
    }

    public void setSubscription(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this.actual, this, dxDJysLV5r);
    }

    public AsyncSubscription(C9997Wja3o2vx62 wja3o2vx62) {
        this();
        this.resource.lazySet(wja3o2vx62);
    }
}
