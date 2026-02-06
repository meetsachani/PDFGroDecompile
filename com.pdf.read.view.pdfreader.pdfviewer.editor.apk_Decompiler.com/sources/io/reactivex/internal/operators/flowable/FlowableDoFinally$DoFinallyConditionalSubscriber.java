package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;
import oOOO0O0O.oO0Oo00.C7895DxDJysLV5r;
import oOOO0O0O.oO0Oo00.C7896HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableDoFinally$DoFinallyConditionalSubscriber<T> extends BasicIntQueueSubscription<T> implements C7896HISPj7KHQ7 {
    private static final long serialVersionUID = 4109457741734051389L;
    final C7896HISPj7KHQ7 downstream;
    final C7864HISPj7KHQ7 onFinally;
    C7895DxDJysLV5r qs;
    boolean syncFused;
    DxDJysLV5r upstream;

    public FlowableDoFinally$DoFinallyConditionalSubscriber(C7896HISPj7KHQ7 hISPj7KHQ7, C7864HISPj7KHQ7 hISPj7KHQ72) {
        this.downstream = hISPj7KHQ7;
        this.onFinally = hISPj7KHQ72;
    }

    public void cancel() {
        this.upstream.cancel();
        runFinally();
    }

    public void clear() {
        this.qs.clear();
    }

    public boolean isEmpty() {
        return this.qs.isEmpty();
    }

    public void onComplete() {
        this.downstream.onComplete();
        runFinally();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
        runFinally();
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            if (dxDJysLV5r instanceof C7895DxDJysLV5r) {
                this.qs = (C7895DxDJysLV5r) dxDJysLV5r;
            }
            this.downstream.onSubscribe(this);
        }
    }

    public T poll() throws Exception {
        T poll = this.qs.poll();
        if (poll == null && this.syncFused) {
            runFinally();
        }
        return poll;
    }

    public void request(long j) {
        this.upstream.request(j);
    }

    public int requestFusion(int i) {
        C7895DxDJysLV5r dxDJysLV5r = this.qs;
        boolean z = false;
        if (dxDJysLV5r == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = dxDJysLV5r.requestFusion(i);
        if (requestFusion != 0) {
            if (requestFusion == 1) {
                z = true;
            }
            this.syncFused = z;
        }
        return requestFusion;
    }

    public void runFinally() {
        if (compareAndSet(0, 1)) {
            try {
                this.onFinally.run();
            } catch (Throwable th) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            }
        }
    }

    public boolean tryOnNext(T t) {
        return this.downstream.tryOnNext(t);
    }
}
