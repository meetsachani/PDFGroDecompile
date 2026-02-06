package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o0o0.C8136DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8137HISPj7KHQ7;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableObserveOn$ObserveOnConditionalSubscriber<T> extends FlowableObserveOn$BaseObserveOnSubscriber<T> {
    private static final long serialVersionUID = 644624475404284533L;
    long consumed;
    final C8137HISPj7KHQ7 downstream;

    public FlowableObserveOn$ObserveOnConditionalSubscriber(C8137HISPj7KHQ7 hISPj7KHQ7, C8082OooO0o0 oooO0o0, boolean z, int i) {
        super(oooO0o0, z, i);
        this.downstream = hISPj7KHQ7;
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            if (dxDJysLV5r instanceof C8136DxDJysLV5r) {
                C8136DxDJysLV5r dxDJysLV5r2 = (C8136DxDJysLV5r) dxDJysLV5r;
                int requestFusion = dxDJysLV5r2.requestFusion(7);
                if (requestFusion == 1) {
                    this.sourceMode = 1;
                    this.queue = dxDJysLV5r2;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    return;
                } else if (requestFusion == 2) {
                    this.sourceMode = 2;
                    this.queue = dxDJysLV5r2;
                    this.downstream.onSubscribe(this);
                    dxDJysLV5r.request((long) this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request((long) this.prefetch);
        }
    }

    public T poll() throws Throwable {
        T poll = this.queue.poll();
        if (!(poll == null || this.sourceMode == 1)) {
            long j = this.consumed + 1;
            if (j == ((long) this.limit)) {
                this.consumed = 0;
                this.upstream.request(j);
            } else {
                this.consumed = j;
            }
        }
        return poll;
    }

    public void runAsync() {
        int i;
        C8137HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        C8138R7N8DF4OVS r7n8df4ovs = this.queue;
        long j = this.produced;
        long j2 = this.consumed;
        int i2 = 1;
        do {
            long j3 = this.requested.get();
            while (true) {
                i = (j > j3 ? 1 : (j == j3 ? 0 : -1));
                if (i == 0) {
                    break;
                }
                boolean z = this.done;
                try {
                    Object poll = r7n8df4ovs.poll();
                    boolean z2 = poll == null;
                    if (!checkTerminated(z, z2, hISPj7KHQ7)) {
                        if (z2) {
                            break;
                        }
                        if (hISPj7KHQ7.tryOnNext(poll)) {
                            j++;
                        }
                        j2++;
                        if (j2 == ((long) this.limit)) {
                            this.upstream.request(j2);
                            j2 = 0;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    C3607eyd3OXAZgV.Oooo0OO(th);
                    this.cancelled = true;
                    this.upstream.cancel();
                    r7n8df4ovs.clear();
                    hISPj7KHQ7.onError(th);
                    throw null;
                }
            }
            if (i != 0 || !checkTerminated(this.done, r7n8df4ovs.isEmpty(), hISPj7KHQ7)) {
                this.produced = j;
                this.consumed = j2;
                i2 = addAndGet(-i2);
            } else {
                return;
            }
        } while (i2 != 0);
    }

    public void runBackfused() {
        int i = 1;
        while (!this.cancelled) {
            boolean z = this.done;
            this.downstream.onNext((Object) null);
            if (z) {
                this.cancelled = true;
                Throwable th = this.error;
                if (th != null) {
                    this.downstream.onError(th);
                } else {
                    this.downstream.onComplete();
                }
                throw null;
            }
            i = addAndGet(-i);
            if (i == 0) {
                return;
            }
        }
    }

    public void runSync() {
        C8137HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        C8138R7N8DF4OVS r7n8df4ovs = this.queue;
        long j = this.produced;
        int i = 1;
        do {
            long j2 = this.requested.get();
            while (j != j2) {
                try {
                    Object poll = r7n8df4ovs.poll();
                    if (!this.cancelled) {
                        if (poll == null) {
                            this.cancelled = true;
                            hISPj7KHQ7.onComplete();
                            throw null;
                        } else if (hISPj7KHQ7.tryOnNext(poll)) {
                            j++;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    C3607eyd3OXAZgV.Oooo0OO(th);
                    this.cancelled = true;
                    this.upstream.cancel();
                    hISPj7KHQ7.onError(th);
                    throw null;
                }
            }
            if (!this.cancelled) {
                if (!r7n8df4ovs.isEmpty()) {
                    this.produced = j;
                    i = addAndGet(-i);
                } else {
                    this.cancelled = true;
                    hISPj7KHQ7.onComplete();
                    throw null;
                }
            } else {
                return;
            }
        } while (i != 0);
    }
}
