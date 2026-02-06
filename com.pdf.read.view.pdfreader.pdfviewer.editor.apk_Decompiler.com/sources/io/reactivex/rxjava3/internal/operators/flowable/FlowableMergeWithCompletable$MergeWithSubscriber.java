package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableMergeWithCompletable$MergeWithSubscriber<T> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -4592979584110982903L;
    final eyd3OXAZgV downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    volatile boolean mainDone;
    final AtomicReference<DxDJysLV5r> mainSubscription = new AtomicReference<>();
    volatile boolean otherDone;
    final OtherObserver otherObserver = new OtherObserver(this);
    final AtomicLong requested = new AtomicLong();

    public static final class OtherObserver extends AtomicReference<C9997Wja3o2vx62> implements C8080HISPj7KHQ7 {
        private static final long serialVersionUID = -2935427570954647017L;
        final FlowableMergeWithCompletable$MergeWithSubscriber<?> parent;

        public OtherObserver(FlowableMergeWithCompletable$MergeWithSubscriber<?> flowableMergeWithCompletable$MergeWithSubscriber) {
            this.parent = flowableMergeWithCompletable$MergeWithSubscriber;
        }

        public void onComplete() {
            this.parent.otherComplete();
        }

        public void onError(Throwable th) {
            this.parent.otherError(th);
        }

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }
    }

    public FlowableMergeWithCompletable$MergeWithSubscriber(eyd3OXAZgV eyd3oxazgv) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this.mainSubscription);
        DisposableHelper.dispose(this.otherObserver);
        this.errors.tryTerminateAndReport();
    }

    public void onComplete() {
        this.mainDone = true;
        if (this.otherDone) {
            C5505OooOOO0.o000OOo(this.downstream, this, this.errors);
        }
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this.otherObserver);
        C5505OooOOO0.o000000O(this.downstream, th, this, this.errors);
    }

    public void onNext(T t) {
        C5505OooOOO0.o00000(this.downstream, t, this, this.errors);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this.mainSubscription, this.requested, dxDJysLV5r);
    }

    public void otherComplete() {
        this.otherDone = true;
        if (this.mainDone) {
            C5505OooOOO0.o000OOo(this.downstream, this, this.errors);
        }
    }

    public void otherError(Throwable th) {
        SubscriptionHelper.cancel(this.mainSubscription);
        C5505OooOOO0.o000000O(this.downstream, th, this, this.errors);
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.mainSubscription, this.requested, j);
    }
}
