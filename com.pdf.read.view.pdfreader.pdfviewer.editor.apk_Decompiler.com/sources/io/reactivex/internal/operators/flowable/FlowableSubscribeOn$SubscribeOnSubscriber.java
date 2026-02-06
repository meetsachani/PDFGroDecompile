package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O0Oo.C3813Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableSubscribeOn$SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements C7800SJowARcXwM, DxDJysLV5r, Runnable {
    private static final long serialVersionUID = 8094547886072529208L;
    final eyd3OXAZgV downstream;
    final boolean nonScheduledRequests;
    final AtomicLong requested = new AtomicLong();
    Wja3o2vx62 source;
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();
    final C7794OooOOO0 worker;

    public FlowableSubscribeOn$SubscribeOnSubscriber(eyd3OXAZgV eyd3oxazgv, C7794OooOOO0 oooOOO0, Wja3o2vx62 wja3o2vx62, boolean z) {
        this.downstream = eyd3oxazgv;
        this.worker = oooOOO0;
        this.source = wja3o2vx62;
        this.nonScheduledRequests = !z;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        this.worker.dispose();
    }

    public void onComplete() {
        this.downstream.onComplete();
        this.worker.dispose();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
        this.worker.dispose();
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
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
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
        } else {
            this.worker.HISPj7KHQ7(new C3813Wja3o2vx62((Object) dxDJysLV5r, j, 1));
        }
    }

    public void run() {
        lazySet(Thread.currentThread());
        Wja3o2vx62 wja3o2vx62 = this.source;
        this.source = null;
        wja3o2vx62.subscribe(this);
    }
}
