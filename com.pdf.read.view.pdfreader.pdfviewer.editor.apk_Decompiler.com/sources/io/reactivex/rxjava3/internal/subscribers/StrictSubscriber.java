package io.reactivex.rxjava3.internal.subscribers;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public class StrictSubscriber<T> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -4945028590049415624L;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final AtomicBoolean once = new AtomicBoolean();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();

    public StrictSubscriber(eyd3OXAZgV eyd3oxazgv) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        if (!this.done) {
            SubscriptionHelper.cancel(this.upstream);
        }
    }

    public void onComplete() {
        this.done = true;
        C5505OooOOO0.o000OOo(this.downstream, this, this.error);
    }

    public void onError(Throwable th) {
        this.done = true;
        C5505OooOOO0.o000000O(this.downstream, th, this, this.error);
    }

    public void onNext(T t) {
        C5505OooOOO0.o00000(this.downstream, t, this, this.error);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dxDJysLV5r);
            return;
        }
        dxDJysLV5r.cancel();
        cancel();
        onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
    }

    public void request(long j) {
        if (j <= 0) {
            cancel();
            onError(new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "§3.9 violated: positive request amount required but it was ")));
            return;
        }
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }
}
