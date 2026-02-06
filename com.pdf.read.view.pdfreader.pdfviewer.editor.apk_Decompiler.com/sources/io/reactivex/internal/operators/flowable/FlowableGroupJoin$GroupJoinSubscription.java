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

final class FlowableGroupJoin$GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements DxDJysLV5r, OooO00o {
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
    final Map<Integer, io.reactivex.processors.HISPj7KHQ7> lefts = new LinkedHashMap();
    final C7960HISPj7KHQ7 queue = new C7960HISPj7KHQ7(C7778BsUTWEAMAI.o0000OO0);
    final AtomicLong requested = new AtomicLong();
    final C7870eyd3OXAZgV resultSelector;
    final C7867SJowARcXwM rightEnd;
    int rightIndex;
    final Map<Integer, TRight> rights = new LinkedHashMap();

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object] */
    public FlowableGroupJoin$GroupJoinSubscription(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, C7867SJowARcXwM sJowARcXwM2, C7870eyd3OXAZgV eyd3oxazgv2) {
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
            int i = 1;
            while (!this.cancelled) {
                if (this.error.get() != null) {
                    hISPj7KHQ7.clear();
                    cancelAll();
                    errorAll(eyd3oxazgv);
                    return;
                }
                boolean z = this.active.get() == 0;
                Integer num = (Integer) hISPj7KHQ7.poll();
                boolean z2 = num == null;
                if (z && z2) {
                    for (io.reactivex.processors.HISPj7KHQ7 onComplete : this.lefts.values()) {
                        onComplete.onComplete();
                    }
                    this.lefts.clear();
                    this.rights.clear();
                    this.disposables.dispose();
                    eyd3oxazgv.onComplete();
                    return;
                } else if (z2) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    Object poll = hISPj7KHQ7.poll();
                    if (num == LEFT_VALUE) {
                        io.reactivex.processors.HISPj7KHQ7 hISPj7KHQ72 = new io.reactivex.processors.HISPj7KHQ7(C7778BsUTWEAMAI.o0000OO0, (Runnable) null);
                        int i2 = this.leftIndex;
                        this.leftIndex = i2 + 1;
                        this.lefts.put(Integer.valueOf(i2), hISPj7KHQ72);
                        try {
                            Object apply = this.leftEnd.apply(poll);
                            C7880Wja3o2vx62.Wja3o2vx62(apply, "The leftEnd returned a null Publisher");
                            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
                            FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber = new FlowableGroupJoin$LeftRightEndSubscriber(this, true, i2);
                            this.disposables.Wja3o2vx62(flowableGroupJoin$LeftRightEndSubscriber);
                            wja3o2vx62.subscribe(flowableGroupJoin$LeftRightEndSubscriber);
                            if (this.error.get() != null) {
                                hISPj7KHQ7.clear();
                                cancelAll();
                                errorAll(eyd3oxazgv);
                                return;
                            }
                            try {
                                Object apply2 = this.resultSelector.apply(poll, hISPj7KHQ72);
                                C7880Wja3o2vx62.Wja3o2vx62(apply2, "The resultSelector returned a null value");
                                if (this.requested.get() != 0) {
                                    eyd3oxazgv.onNext(apply2);
                                    C4651Wja3o2vx62.OoooO(this.requested, 1);
                                    for (TRight onNext : this.rights.values()) {
                                        hISPj7KHQ72.onNext(onNext);
                                    }
                                } else {
                                    fail(new MissingBackpressureException("Could not emit value due to lack of requests"), eyd3oxazgv, hISPj7KHQ7);
                                    return;
                                }
                            } catch (Throwable th) {
                                fail(th, eyd3oxazgv, hISPj7KHQ7);
                                return;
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
                            Object apply3 = this.rightEnd.apply(poll);
                            C7880Wja3o2vx62.Wja3o2vx62(apply3, "The rightEnd returned a null Publisher");
                            Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) apply3;
                            FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber2 = new FlowableGroupJoin$LeftRightEndSubscriber(this, false, i3);
                            this.disposables.Wja3o2vx62(flowableGroupJoin$LeftRightEndSubscriber2);
                            wja3o2vx622.subscribe(flowableGroupJoin$LeftRightEndSubscriber2);
                            if (this.error.get() != null) {
                                hISPj7KHQ7.clear();
                                cancelAll();
                                errorAll(eyd3oxazgv);
                                return;
                            }
                            for (io.reactivex.processors.HISPj7KHQ7 onNext2 : this.lefts.values()) {
                                onNext2.onNext(poll);
                            }
                        } catch (Throwable th3) {
                            fail(th3, eyd3oxazgv, hISPj7KHQ7);
                            return;
                        }
                    } else if (num == LEFT_CLOSE) {
                        FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber3 = (FlowableGroupJoin$LeftRightEndSubscriber) poll;
                        io.reactivex.processors.HISPj7KHQ7 remove = this.lefts.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber3.index));
                        this.disposables.HISPj7KHQ7(flowableGroupJoin$LeftRightEndSubscriber3);
                        if (remove != null) {
                            remove.onComplete();
                        }
                    } else if (num == RIGHT_CLOSE) {
                        FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber4 = (FlowableGroupJoin$LeftRightEndSubscriber) poll;
                        this.rights.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber4.index));
                        this.disposables.HISPj7KHQ7(flowableGroupJoin$LeftRightEndSubscriber4);
                    }
                }
            }
            hISPj7KHQ7.clear();
        }
    }

    public void errorAll(eyd3OXAZgV eyd3oxazgv) {
        Throwable Wja3o2vx62 = io.reactivex.internal.util.HISPj7KHQ7.Wja3o2vx62(this.error);
        for (io.reactivex.processors.HISPj7KHQ7 onError : this.lefts.values()) {
            onError.onError(Wja3o2vx62);
        }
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
