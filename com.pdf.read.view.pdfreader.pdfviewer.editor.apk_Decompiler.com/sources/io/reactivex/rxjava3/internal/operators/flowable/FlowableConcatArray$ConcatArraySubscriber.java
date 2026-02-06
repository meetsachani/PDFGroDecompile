package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableConcatArray$ConcatArraySubscriber<T> extends SubscriptionArbiter implements R7N8DF4OVS {
    private static final long serialVersionUID = -8158322871608889516L;
    final boolean delayError;
    final eyd3OXAZgV downstream;
    List<Throwable> errors;
    int index;
    long produced;
    final Wja3o2vx62[] sources;
    final AtomicInteger wip = new AtomicInteger();

    public FlowableConcatArray$ConcatArraySubscriber(Wja3o2vx62[] wja3o2vx62Arr, boolean z, eyd3OXAZgV eyd3oxazgv) {
        super(false);
        this.downstream = eyd3oxazgv;
        this.sources = wja3o2vx62Arr;
        this.delayError = z;
    }

    public void onComplete() {
        if (this.wip.getAndIncrement() == 0) {
            Wja3o2vx62[] wja3o2vx62Arr = this.sources;
            int length = wja3o2vx62Arr.length;
            int i = this.index;
            while (i != length) {
                Wja3o2vx62 wja3o2vx62 = wja3o2vx62Arr[i];
                if (wja3o2vx62 == null) {
                    NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                    if (this.delayError) {
                        List list = this.errors;
                        if (list == null) {
                            list = new ArrayList((length - i) + 1);
                            this.errors = list;
                        }
                        list.add(nullPointerException);
                        i++;
                    } else {
                        this.downstream.onError(nullPointerException);
                        return;
                    }
                } else {
                    long j = this.produced;
                    if (j != 0) {
                        this.produced = 0;
                        produced(j);
                    }
                    wja3o2vx62.subscribe(this);
                    i++;
                    this.index = i;
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
            List<Throwable> list2 = this.errors;
            if (list2 == null) {
                this.downstream.onComplete();
            } else if (list2.size() == 1) {
                this.downstream.onError(list2.get(0));
            } else {
                this.downstream.onError(new CompositeException((Iterable<? extends Throwable>) list2));
            }
        }
    }

    public void onError(Throwable th) {
        if (this.delayError) {
            List list = this.errors;
            if (list == null) {
                list = new ArrayList((this.sources.length - this.index) + 1);
                this.errors = list;
            }
            list.add(th);
            onComplete();
            return;
        }
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        setSubscription(dxDJysLV5r);
    }
}
