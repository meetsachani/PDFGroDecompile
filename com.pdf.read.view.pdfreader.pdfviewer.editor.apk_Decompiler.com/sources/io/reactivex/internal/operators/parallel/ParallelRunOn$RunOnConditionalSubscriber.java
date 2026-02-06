package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0Oo00.C7896HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class ParallelRunOn$RunOnConditionalSubscriber<T> extends ParallelRunOn$BaseRunOnSubscriber<T> {
    private static final long serialVersionUID = 1075119423897941642L;
    final C7896HISPj7KHQ7 downstream;

    public ParallelRunOn$RunOnConditionalSubscriber(C7896HISPj7KHQ7 hISPj7KHQ7, int i, SpscArrayQueue<T> spscArrayQueue, C7794OooOOO0 oooOOO0) {
        super(i, spscArrayQueue, oooOOO0);
        this.downstream = hISPj7KHQ7;
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request((long) this.prefetch);
        }
    }

    public void run() {
        int i;
        Throwable th;
        int i2 = this.consumed;
        SpscArrayQueue<T> spscArrayQueue = this.queue;
        C7896HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        int i3 = this.limit;
        int i4 = 1;
        while (true) {
            long j = this.requested.get();
            long j2 = 0;
            while (true) {
                i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                if (i == 0) {
                    break;
                } else if (this.cancelled) {
                    spscArrayQueue.clear();
                    return;
                } else {
                    boolean z = this.done;
                    if (!z || (th = this.error) == null) {
                        T poll = spscArrayQueue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            hISPj7KHQ7.onComplete();
                            this.worker.dispose();
                            return;
                        } else if (z2) {
                            break;
                        } else {
                            if (hISPj7KHQ7.tryOnNext(poll)) {
                                j2++;
                            }
                            i2++;
                            if (i2 == i3) {
                                this.upstream.request((long) i2);
                                i2 = 0;
                            }
                        }
                    } else {
                        spscArrayQueue.clear();
                        hISPj7KHQ7.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
            }
            if (i == 0) {
                if (this.cancelled) {
                    spscArrayQueue.clear();
                    return;
                } else if (this.done) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        spscArrayQueue.clear();
                        hISPj7KHQ7.onError(th2);
                        this.worker.dispose();
                        return;
                    } else if (spscArrayQueue.isEmpty()) {
                        hISPj7KHQ7.onComplete();
                        this.worker.dispose();
                        return;
                    }
                }
            }
            if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                this.requested.addAndGet(-j2);
            }
            int i5 = get();
            if (i5 == i4) {
                this.consumed = i2;
                i4 = addAndGet(-i4);
                if (i4 == 0) {
                    return;
                }
            } else {
                i4 = i5;
            }
        }
    }
}
