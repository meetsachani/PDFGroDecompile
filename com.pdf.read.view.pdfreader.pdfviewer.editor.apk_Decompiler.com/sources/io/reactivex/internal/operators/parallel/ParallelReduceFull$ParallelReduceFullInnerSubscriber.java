package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7870eyd3OXAZgV;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class ParallelReduceFull$ParallelReduceFullInnerSubscriber<T> extends AtomicReference<DxDJysLV5r> implements C7800SJowARcXwM {
    private static final long serialVersionUID = -7954444275102466525L;
    boolean done;
    final ParallelReduceFull$ParallelReduceFullMainSubscriber<T> parent;
    final C7870eyd3OXAZgV reducer;
    T value;

    public ParallelReduceFull$ParallelReduceFullInnerSubscriber(ParallelReduceFull$ParallelReduceFullMainSubscriber<T> parallelReduceFull$ParallelReduceFullMainSubscriber, C7870eyd3OXAZgV eyd3oxazgv) {
        this.parent = parallelReduceFull$ParallelReduceFullMainSubscriber;
        this.reducer = eyd3oxazgv;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            this.parent.innerComplete(this.value);
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            return;
        }
        this.done = true;
        this.parent.innerError(th);
    }

    public void onNext(T t) {
        if (!this.done) {
            T t2 = this.value;
            if (t2 == null) {
                this.value = t;
                return;
            }
            try {
                T apply = this.reducer.apply(t2, t);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The reducer returned a null value");
                this.value = apply;
            } catch (Throwable th) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                ((DxDJysLV5r) get()).cancel();
                onError(th);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.setOnce(this, dxDJysLV5r, Long.MAX_VALUE);
    }
}
