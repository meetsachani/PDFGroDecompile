package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

public class SubscriptionArbiter extends AtomicInteger implements DxDJysLV5r {
    private static final long serialVersionUID = -2189523197179400958L;
    DxDJysLV5r actual;
    final boolean cancelOnReplace;
    volatile boolean cancelled;
    final AtomicLong missedProduced = new AtomicLong();
    final AtomicLong missedRequested = new AtomicLong();
    final AtomicReference<DxDJysLV5r> missedSubscription = new AtomicReference<>();
    long requested;
    protected boolean unbounded;

    public SubscriptionArbiter(boolean z) {
        this.cancelOnReplace = z;
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            drain();
        }
    }

    public final void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public final void drainLoop() {
        int i = 1;
        long j = 0;
        DxDJysLV5r dxDJysLV5r = null;
        do {
            DxDJysLV5r dxDJysLV5r2 = this.missedSubscription.get();
            if (dxDJysLV5r2 != null) {
                dxDJysLV5r2 = this.missedSubscription.getAndSet((Object) null);
            }
            long j2 = this.missedRequested.get();
            if (j2 != 0) {
                j2 = this.missedRequested.getAndSet(0);
            }
            long j3 = this.missedProduced.get();
            if (j3 != 0) {
                j3 = this.missedProduced.getAndSet(0);
            }
            DxDJysLV5r dxDJysLV5r3 = this.actual;
            if (this.cancelled) {
                if (dxDJysLV5r3 != null) {
                    dxDJysLV5r3.cancel();
                    this.actual = null;
                }
                if (dxDJysLV5r2 != null) {
                    dxDJysLV5r2.cancel();
                }
            } else {
                long j4 = this.requested;
                if (j4 != Long.MAX_VALUE) {
                    j4 = C4651Wja3o2vx62.OooO00o(j4, j2);
                    if (j4 != Long.MAX_VALUE) {
                        j4 -= j3;
                        if (j4 < 0) {
                            SubscriptionHelper.reportMoreProduced(j4);
                            j4 = 0;
                        }
                    }
                    this.requested = j4;
                }
                if (dxDJysLV5r2 != null) {
                    if (dxDJysLV5r3 != null && this.cancelOnReplace) {
                        dxDJysLV5r3.cancel();
                    }
                    this.actual = dxDJysLV5r2;
                    if (j4 != 0) {
                        j = C4651Wja3o2vx62.OooO00o(j, j4);
                        dxDJysLV5r = dxDJysLV5r2;
                    }
                } else if (!(dxDJysLV5r3 == null || j2 == 0)) {
                    j = C4651Wja3o2vx62.OooO00o(j, j2);
                    dxDJysLV5r = dxDJysLV5r3;
                }
            }
            i = addAndGet(-i);
        } while (i != 0);
        if (j != 0) {
            dxDJysLV5r.request(j);
        }
    }

    public final boolean isCancelled() {
        return this.cancelled;
    }

    public final boolean isUnbounded() {
        return this.unbounded;
    }

    public final void produced(long j) {
        if (!this.unbounded) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                C4651Wja3o2vx62.SJowARcXwM(this.missedProduced, j);
                drain();
                return;
            }
            long j2 = this.requested;
            if (j2 != Long.MAX_VALUE) {
                long j3 = j2 - j;
                if (j3 < 0) {
                    SubscriptionHelper.reportMoreProduced(j3);
                    j3 = 0;
                }
                this.requested = j3;
            }
            if (decrementAndGet() != 0) {
                drainLoop();
            }
        }
    }

    public final void request(long j) {
        if (SubscriptionHelper.validate(j) && !this.unbounded) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                C4651Wja3o2vx62.SJowARcXwM(this.missedRequested, j);
                drain();
                return;
            }
            long j2 = this.requested;
            if (j2 != Long.MAX_VALUE) {
                long OooO00o = C4651Wja3o2vx62.OooO00o(j2, j);
                this.requested = OooO00o;
                if (OooO00o == Long.MAX_VALUE) {
                    this.unbounded = true;
                }
            }
            DxDJysLV5r dxDJysLV5r = this.actual;
            if (decrementAndGet() != 0) {
                drainLoop();
            }
            if (dxDJysLV5r != null) {
                dxDJysLV5r.request(j);
            }
        }
    }

    public final void setSubscription(DxDJysLV5r dxDJysLV5r) {
        if (this.cancelled) {
            dxDJysLV5r.cancel();
            return;
        }
        C7880Wja3o2vx62.Wja3o2vx62(dxDJysLV5r, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            DxDJysLV5r andSet = this.missedSubscription.getAndSet(dxDJysLV5r);
            if (andSet != null && this.cancelOnReplace) {
                andSet.cancel();
            }
            drain();
            return;
        }
        DxDJysLV5r dxDJysLV5r2 = this.actual;
        if (dxDJysLV5r2 != null && this.cancelOnReplace) {
            dxDJysLV5r2.cancel();
        }
        this.actual = dxDJysLV5r;
        long j = this.requested;
        if (decrementAndGet() != 0) {
            drainLoop();
        }
        if (j != 0) {
            dxDJysLV5r.request(j);
        }
    }
}
