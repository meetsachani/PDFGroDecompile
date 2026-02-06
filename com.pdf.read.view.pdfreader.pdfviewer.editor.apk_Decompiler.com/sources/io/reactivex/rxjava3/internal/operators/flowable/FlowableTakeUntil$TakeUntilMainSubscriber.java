package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableTakeUntil$TakeUntilMainSubscriber<T> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -4945480365982832967L;
    final eyd3OXAZgV downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final FlowableTakeUntil$TakeUntilMainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();

    public final class OtherSubscriber extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS {
        private static final long serialVersionUID = -3592821756711087922L;

        public OtherSubscriber() {
        }

        public void onComplete() {
            SubscriptionHelper.cancel(FlowableTakeUntil$TakeUntilMainSubscriber.this.upstream);
            FlowableTakeUntil$TakeUntilMainSubscriber flowableTakeUntil$TakeUntilMainSubscriber = FlowableTakeUntil$TakeUntilMainSubscriber.this;
            C5505OooOOO0.o000OOo(flowableTakeUntil$TakeUntilMainSubscriber.downstream, flowableTakeUntil$TakeUntilMainSubscriber, flowableTakeUntil$TakeUntilMainSubscriber.error);
        }

        public void onError(Throwable th) {
            SubscriptionHelper.cancel(FlowableTakeUntil$TakeUntilMainSubscriber.this.upstream);
            FlowableTakeUntil$TakeUntilMainSubscriber flowableTakeUntil$TakeUntilMainSubscriber = FlowableTakeUntil$TakeUntilMainSubscriber.this;
            C5505OooOOO0.o000000O(flowableTakeUntil$TakeUntilMainSubscriber.downstream, th, flowableTakeUntil$TakeUntilMainSubscriber, flowableTakeUntil$TakeUntilMainSubscriber.error);
        }

        public void onNext(Object obj) {
            SubscriptionHelper.cancel(this);
            onComplete();
        }

        public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
            SubscriptionHelper.setOnce(this, dxDJysLV5r, Long.MAX_VALUE);
        }
    }

    public FlowableTakeUntil$TakeUntilMainSubscriber(eyd3OXAZgV eyd3oxazgv) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        SubscriptionHelper.cancel(this.other);
    }

    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        C5505OooOOO0.o000OOo(this.downstream, this, this.error);
    }

    public void onError(Throwable th) {
        SubscriptionHelper.cancel(this.other);
        C5505OooOOO0.o000000O(this.downstream, th, this, this.error);
    }

    public void onNext(T t) {
        C5505OooOOO0.o00000(this.downstream, t, this, this.error);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dxDJysLV5r);
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }
}
