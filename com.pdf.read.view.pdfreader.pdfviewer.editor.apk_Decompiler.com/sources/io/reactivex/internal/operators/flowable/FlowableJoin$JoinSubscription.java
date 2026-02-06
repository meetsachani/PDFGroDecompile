package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7870eyd3OXAZgV;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableJoin$JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements DxDJysLV5r, OooO00o {
    static final Integer LEFT_CLOSE = 3;
    static final Integer LEFT_VALUE = 1;
    static final Integer RIGHT_CLOSE = 4;
    static final Integer RIGHT_VALUE = 2;
    private static final long serialVersionUID = -6071216598687999801L;
    final AtomicInteger active;
    volatile boolean cancelled;
    final HISPj7KHQ7 disposables = new Object();
    final eyd3OXAZgV downstream;
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final C7867SJowARcXwM leftEnd;
    int leftIndex;
    final Map<Integer, TLeft> lefts = new LinkedHashMap();
    final C7960HISPj7KHQ7 queue = new C7960HISPj7KHQ7(C7778BsUTWEAMAI.o0000OO0);
    final AtomicLong requested = new AtomicLong();
    final C7870eyd3OXAZgV resultSelector;
    final C7867SJowARcXwM rightEnd;
    int rightIndex;
    final Map<Integer, TRight> rights = new LinkedHashMap();

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object] */
    public FlowableJoin$JoinSubscription(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, C7867SJowARcXwM sJowARcXwM2, C7870eyd3OXAZgV eyd3oxazgv2) {
        this.downstream = eyd3oxazgv;
        this.leftEnd = sJowARcXwM;
        this.rightEnd = sJowARcXwM2;
        this.resultSelector = eyd3oxazgv2;
        this.active = new AtomicInteger(2);
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            cancelAll();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void cancelAll() {
        this.disposables.dispose();
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            boolean z = true;
            int i = 1;
            while (!this.cancelled) {
                if (this.error.get() != null) {
                    hISPj7KHQ7.clear();
                    cancelAll();
                    errorAll(eyd3oxazgv);
                    return;
                }
                boolean z2 = this.active.get() == 0 ? z : false;
                Integer num = (Integer) hISPj7KHQ7.poll();
                boolean z3 = num == null ? z : false;
                if (z2 && z3) {
                    this.lefts.clear();
                    this.rights.clear();
                    this.disposables.dispose();
                    eyd3oxazgv.onComplete();
                    return;
                } else if (z3) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    Object poll = hISPj7KHQ7.poll();
                    if (num == LEFT_VALUE) {
                        int i2 = this.leftIndex;
                        this.leftIndex = i2 + 1;
                        this.lefts.put(Integer.valueOf(i2), poll);
                        try {
                            Object apply = this.leftEnd.apply(poll);
                            C7880Wja3o2vx62.Wja3o2vx62(apply, "The leftEnd returned a null Publisher");
                            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
                            FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber = new FlowableGroupJoin$LeftRightEndSubscriber(this, z, i2);
                            this.disposables.Wja3o2vx62(flowableGroupJoin$LeftRightEndSubscriber);
                            wja3o2vx62.subscribe(flowableGroupJoin$LeftRightEndSubscriber);
                            if (this.error.get() != null) {
                                hISPj7KHQ7.clear();
                                cancelAll();
                                errorAll(eyd3oxazgv);
                                return;
                            }
                            long j = this.requested.get();
                            long j2 = 0;
                            for (TRight apply2 : this.rights.values()) {
                                try {
                                    Object apply3 = this.resultSelector.apply(poll, apply2);
                                    C7880Wja3o2vx62.Wja3o2vx62(apply3, "The resultSelector returned a null value");
                                    if (j2 != j) {
                                        eyd3oxazgv.onNext(apply3);
                                        j2++;
                                    } else {
                                        io.reactivex.internal.util.HISPj7KHQ7.HISPj7KHQ7(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                        hISPj7KHQ7.clear();
                                        cancelAll();
                                        errorAll(eyd3oxazgv);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    fail(th, eyd3oxazgv, hISPj7KHQ7);
                                    return;
                                }
                            }
                            if (j2 != 0) {
                                C4651Wja3o2vx62.OoooO(this.requested, j2);
                            }
                        } catch (Throwable th2) {
                            fail(th2, eyd3oxazgv, hISPj7KHQ7);
                            return;
                        }
                    } else if (num == RIGHT_VALUE) {
                        int i3 = this.rightIndex;
                        this.rightIndex = i3 + 1;
                        this.rights.put(Integer.valueOf(i3), poll);
                        try {
                            Object apply4 = this.rightEnd.apply(poll);
                            C7880Wja3o2vx62.Wja3o2vx62(apply4, "The rightEnd returned a null Publisher");
                            Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) apply4;
                            FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber2 = new FlowableGroupJoin$LeftRightEndSubscriber(this, false, i3);
                            this.disposables.Wja3o2vx62(flowableGroupJoin$LeftRightEndSubscriber2);
                            wja3o2vx622.subscribe(flowableGroupJoin$LeftRightEndSubscriber2);
                            if (this.error.get() != null) {
                                hISPj7KHQ7.clear();
                                cancelAll();
                                errorAll(eyd3oxazgv);
                                return;
                            }
                            long j3 = this.requested.get();
                            long j4 = 0;
                            for (TLeft apply5 : this.lefts.values()) {
                                try {
                                    Object apply6 = this.resultSelector.apply(apply5, poll);
                                    C7880Wja3o2vx62.Wja3o2vx62(apply6, "The resultSelector returned a null value");
                                    if (j4 != j3) {
                                        eyd3oxazgv.onNext(apply6);
                                        j4++;
                                    } else {
                                        io.reactivex.internal.util.HISPj7KHQ7.HISPj7KHQ7(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                        hISPj7KHQ7.clear();
                                        cancelAll();
                                        errorAll(eyd3oxazgv);
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    fail(th3, eyd3oxazgv, hISPj7KHQ7);
                                    return;
                                }
                            }
                            if (j4 != 0) {
                                C4651Wja3o2vx62.OoooO(this.requested, j4);
                            }
                        } catch (Throwable th4) {
                            fail(th4, eyd3oxazgv, hISPj7KHQ7);
                            return;
                        }
                    } else if (num == LEFT_CLOSE) {
                        FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber3 = (FlowableGroupJoin$LeftRightEndSubscriber) poll;
                        this.lefts.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber3.index));
                        this.disposables.HISPj7KHQ7(flowableGroupJoin$LeftRightEndSubscriber3);
                    } else if (num == RIGHT_CLOSE) {
                        FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber4 = (FlowableGroupJoin$LeftRightEndSubscriber) poll;
                        this.rights.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber4.index));
                        this.disposables.HISPj7KHQ7(flowableGroupJoin$LeftRightEndSubscriber4);
                    }
                    z = true;
                }
            }
            hISPj7KHQ7.clear();
        }
    }

    public void errorAll(eyd3OXAZgV eyd3oxazgv) {
        Throwable Wja3o2vx62 = io.reactivex.internal.util.HISPj7KHQ7.Wja3o2vx62(this.error);
        this.lefts.clear();
        this.rights.clear();
        eyd3oxazgv.onError(Wja3o2vx62);
    }

    public void fail(Throwable th, eyd3OXAZgV eyd3oxazgv, cWbN6pumKk cwbn6pumkk) {
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
        io.reactivex.internal.util.HISPj7KHQ7.HISPj7KHQ7(this.error, th);
        cwbn6pumkk.clear();
        cancelAll();
        errorAll(eyd3oxazgv);
    }

    public void innerClose(boolean z, FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber) {
        synchronized (this) {
            try {
                this.queue.HISPj7KHQ7(z ? LEFT_CLOSE : RIGHT_CLOSE, flowableGroupJoin$LeftRightEndSubscriber);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        drain();
    }

    public void innerCloseError(Throwable th) {
        if (io.reactivex.internal.util.HISPj7KHQ7.HISPj7KHQ7(this.error, th)) {
            drain();
        } else {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
        }
    }

    public void innerComplete(FlowableGroupJoin$LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber) {
        this.disposables.eyd3OXAZgV(flowableGroupJoin$LeftRightSubscriber);
        this.active.decrementAndGet();
        drain();
    }

    public void innerError(Throwable th) {
        if (io.reactivex.internal.util.HISPj7KHQ7.HISPj7KHQ7(this.error, th)) {
            this.active.decrementAndGet();
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void innerValue(boolean z, Object obj) {
        synchronized (this) {
            try {
                this.queue.HISPj7KHQ7(z ? LEFT_VALUE : RIGHT_VALUE, obj);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        drain();
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
        }
    }
}
