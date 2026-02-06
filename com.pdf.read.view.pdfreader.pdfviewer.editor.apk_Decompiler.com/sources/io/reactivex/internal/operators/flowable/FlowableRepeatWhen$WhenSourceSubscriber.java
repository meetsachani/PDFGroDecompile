package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.processors.HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0o000.C8079eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

abstract class FlowableRepeatWhen$WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements C7800SJowARcXwM {
    private static final long serialVersionUID = -5604623027276966720L;
    protected final eyd3OXAZgV downstream;
    protected final C8079eyd3OXAZgV processor;
    private long produced;
    protected final DxDJysLV5r receiver;

    public FlowableRepeatWhen$WhenSourceSubscriber(eyd3OXAZgV eyd3oxazgv, C8079eyd3OXAZgV eyd3oxazgv2, DxDJysLV5r dxDJysLV5r) {
        super(false);
        this.downstream = eyd3oxazgv;
        this.processor = eyd3oxazgv2;
        this.receiver = dxDJysLV5r;
    }

    public final void again(U u) {
        setSubscription(EmptySubscription.INSTANCE);
        long j = this.produced;
        if (j != 0) {
            this.produced = 0;
            produced(j);
        }
        this.receiver.request(1);
        ((HISPj7KHQ7) this.processor).onNext(u);
    }

    public final void cancel() {
        super.cancel();
        this.receiver.cancel();
    }

    public abstract /* synthetic */ void onComplete();

    public abstract /* synthetic */ void onError(Throwable th);

    public final void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }

    public final void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        setSubscription(dxDJysLV5r);
    }
}
