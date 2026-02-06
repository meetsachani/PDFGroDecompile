package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableMergeWithCompletable$MergeWithSubscriber<T> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = -4592979584110982903L;
    final eyd3OXAZgV downstream;
    final AtomicThrowable error = new AtomicThrowable();
    volatile boolean mainDone;
    final AtomicReference<DxDJysLV5r> mainSubscription = new AtomicReference<>();
    volatile boolean otherDone;
    final OtherObserver otherObserver = new OtherObserver(this);
    final AtomicLong requested = new AtomicLong();

    public static final class OtherObserver extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62 {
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

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }
    }

    public FlowableMergeWithCompletable$MergeWithSubscriber(eyd3OXAZgV eyd3oxazgv) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this.mainSubscription);
        DisposableHelper.dispose(this.otherObserver);
    }

    public void onComplete() {
        this.mainDone = true;
        if (this.otherDone) {
            C6676OooO0o.o000000(this.downstream, this, this.error);
        }
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this.otherObserver);
        C6676OooO0o.o000000o(this.downstream, th, this, this.error);
    }

    public void onNext(T t) {
        C6676OooO0o.o00000O0(this.downstream, t, this, this.error);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this.mainSubscription, this.requested, dxDJysLV5r);
    }

    public void otherComplete() {
        this.otherDone = true;
        if (this.mainDone) {
            C6676OooO0o.o000000(this.downstream, this, this.error);
        }
    }

    public void otherError(Throwable th) {
        SubscriptionHelper.cancel(this.mainSubscription);
        C6676OooO0o.o000000o(this.downstream, th, this, this.error);
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.mainSubscription, this.requested, j);
    }
}
