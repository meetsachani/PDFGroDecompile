package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0Oo00.C7895DxDJysLV5r;
import oOOO0O0O.oO0Oo00.C7896HISPj7KHQ7;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableObserveOn$ObserveOnConditionalSubscriber<T> extends FlowableObserveOn$BaseObserveOnSubscriber<T> {
    private static final long serialVersionUID = 644624475404284533L;
    long consumed;
    final C7896HISPj7KHQ7 downstream;

    public FlowableObserveOn$ObserveOnConditionalSubscriber(C7896HISPj7KHQ7 hISPj7KHQ7, C7794OooOOO0 oooOOO0, boolean z, int i) {
        super(oooOOO0, z, i);
        this.downstream = hISPj7KHQ7;
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            if (dxDJysLV5r instanceof C7895DxDJysLV5r) {
                C7895DxDJysLV5r dxDJysLV5r2 = (C7895DxDJysLV5r) dxDJysLV5r;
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

    public T poll() throws Exception {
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
        C7896HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        cWbN6pumKk cwbn6pumkk = this.queue;
        long j = this.produced;
        long j2 = this.consumed;
        int i2 = 1;
        while (true) {
            long j3 = this.requested.get();
            while (true) {
                i = (j > j3 ? 1 : (j == j3 ? 0 : -1));
                if (i == 0) {
                    break;
                }
                boolean z = this.done;
                try {
                    Object poll = cwbn6pumkk.poll();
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
                    oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                    this.cancelled = true;
                    this.upstream.cancel();
                    cwbn6pumkk.clear();
                    hISPj7KHQ7.onError(th);
                    this.worker.dispose();
                    return;
                }
            }
            if (i != 0 || !checkTerminated(this.done, cwbn6pumkk.isEmpty(), hISPj7KHQ7)) {
                int i3 = get();
                if (i2 == i3) {
                    this.produced = j;
                    this.consumed = j2;
                    i2 = addAndGet(-i2);
                    if (i2 == 0) {
                        return;
                    }
                } else {
                    i2 = i3;
                }
            } else {
                return;
            }
        }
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
                this.worker.dispose();
                return;
            }
            i = addAndGet(-i);
            if (i == 0) {
                return;
            }
        }
    }

    public void runSync() {
        C7896HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        cWbN6pumKk cwbn6pumkk = this.queue;
        long j = this.produced;
        int i = 1;
        while (true) {
            long j2 = this.requested.get();
            while (j != j2) {
                try {
                    Object poll = cwbn6pumkk.poll();
                    if (!this.cancelled) {
                        if (poll == null) {
                            this.cancelled = true;
                            hISPj7KHQ7.onComplete();
                            this.worker.dispose();
                            return;
                        } else if (hISPj7KHQ7.tryOnNext(poll)) {
                            j++;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                    this.cancelled = true;
                    this.upstream.cancel();
                    hISPj7KHQ7.onError(th);
                    this.worker.dispose();
                    return;
                }
            }
            if (!this.cancelled) {
                if (cwbn6pumkk.isEmpty()) {
                    this.cancelled = true;
                    hISPj7KHQ7.onComplete();
                    this.worker.dispose();
                    return;
                }
                int i2 = get();
                if (i == i2) {
                    this.produced = j;
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    i = i2;
                }
            } else {
                return;
            }
        }
    }
}
