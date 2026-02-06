package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableSubscribeOn$SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements R7N8DF4OVS, DxDJysLV5r, Runnable {
    private static final long serialVersionUID = 8094547886072529208L;
    final eyd3OXAZgV downstream;
    final boolean nonScheduledRequests;
    final AtomicLong requested = new AtomicLong();
    Wja3o2vx62 source;
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();
    final C8082OooO0o0 worker;

    public FlowableSubscribeOn$SubscribeOnSubscriber(eyd3OXAZgV eyd3oxazgv, C8082OooO0o0 oooO0o0, Wja3o2vx62 wja3o2vx62, boolean z) {
        this.downstream = eyd3oxazgv;
        this.source = wja3o2vx62;
        this.nonScheduledRequests = !z;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        throw null;
    }

    public void onComplete() {
        this.downstream.onComplete();
        throw null;
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
        throw null;
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.setOnce(this.upstream, dxDJysLV5r)) {
            long andSet = this.requested.getAndSet(0);
            if (andSet != 0) {
                requestUpstream(andSet, dxDJysLV5r);
            }
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            DxDJysLV5r dxDJysLV5r = this.upstream.get();
            if (dxDJysLV5r != null) {
                requestUpstream(j, dxDJysLV5r);
                return;
            }
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            DxDJysLV5r dxDJysLV5r2 = this.upstream.get();
            if (dxDJysLV5r2 != null) {
                long andSet = this.requested.getAndSet(0);
                if (andSet != 0) {
                    requestUpstream(andSet, dxDJysLV5r2);
                }
            }
        }
    }

    public void requestUpstream(long j, DxDJysLV5r dxDJysLV5r) {
        if (this.nonScheduledRequests || Thread.currentThread() == get()) {
            dxDJysLV5r.request(j);
            return;
        }
        throw null;
    }

    public void run() {
        lazySet(Thread.currentThread());
        Wja3o2vx62 wja3o2vx62 = this.source;
        this.source = null;
        wja3o2vx62.subscribe(this);
    }
}
