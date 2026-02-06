package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o0O00.C8092HISPj7KHQ7;
import oOOO0O0O.oO0o0o0.C8136DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8137HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableDoFinally$DoFinallyConditionalSubscriber<T> extends BasicIntQueueSubscription<T> implements C8137HISPj7KHQ7 {
    private static final long serialVersionUID = 4109457741734051389L;
    final C8137HISPj7KHQ7 downstream;
    final C8092HISPj7KHQ7 onFinally;
    C8136DxDJysLV5r qs;
    boolean syncFused;
    DxDJysLV5r upstream;

    public FlowableDoFinally$DoFinallyConditionalSubscriber(C8137HISPj7KHQ7 hISPj7KHQ7, C8092HISPj7KHQ7 hISPj7KHQ72) {
        this.downstream = hISPj7KHQ7;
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
            if (dxDJysLV5r instanceof C8136DxDJysLV5r) {
                this.qs = (C8136DxDJysLV5r) dxDJysLV5r;
            }
            this.downstream.onSubscribe(this);
        }
    }

    public T poll() throws Throwable {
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
        C8136DxDJysLV5r dxDJysLV5r = this.qs;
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
                this.onFinally.getClass();
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                C8252OooO0OO.OooOo00(th);
            }
        }
    }

    public boolean tryOnNext(T t) {
        return this.downstream.tryOnNext(t);
    }
}
