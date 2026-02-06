package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.subjects.HISPj7KHQ7;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.DxDJysLV5r;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O00.C8096eyd3OXAZgV;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableGroupJoin$GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements C9997Wja3o2vx62, Wja3o2vx62 {
    static final Integer LEFT_CLOSE = 3;
    static final Integer LEFT_VALUE = 1;
    static final Integer RIGHT_CLOSE = 4;
    static final Integer RIGHT_VALUE = 2;
    private static final long serialVersionUID = -6071216598687999801L;
    final AtomicInteger active;
    volatile boolean cancelled;
    final C9996HISPj7KHQ7 disposables = new Object();
    final C8081OooO0Oo downstream;
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final SJowARcXwM leftEnd;
    int leftIndex;
    final Map<Integer, HISPj7KHQ7> lefts = new LinkedHashMap();
    final C8140cWbN6pumKk queue = new C8140cWbN6pumKk(DxDJysLV5r.o0000OO0);
    final C8096eyd3OXAZgV resultSelector;
    final SJowARcXwM rightEnd;
    int rightIndex;
    final Map<Integer, TRight> rights = new LinkedHashMap();

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.ooOOoOoo.HISPj7KHQ7] */
    public ObservableGroupJoin$GroupJoinDisposable(C8081OooO0Oo oooO0Oo, SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, C8096eyd3OXAZgV eyd3oxazgv) {
        this.downstream = oooO0Oo;
        this.leftEnd = sJowARcXwM;
        this.rightEnd = sJowARcXwM2;
        this.resultSelector = eyd3oxazgv;
        this.active = new AtomicInteger(2);
    }

    public void cancelAll() {
        this.disposables.dispose();
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            cancelAll();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C8140cWbN6pumKk cwbn6pumkk = this.queue;
            C8081OooO0Oo oooO0Oo = this.downstream;
            int i = 1;
            while (!this.cancelled) {
                if (this.error.get() != null) {
                    cwbn6pumkk.clear();
                    cancelAll();
                    errorAll(oooO0Oo);
                    return;
                }
                boolean z = this.active.get() == 0;
                Integer num = (Integer) cwbn6pumkk.poll();
                boolean z2 = num == null;
                if (z && z2) {
                    for (HISPj7KHQ7 onComplete : this.lefts.values()) {
                        onComplete.onComplete();
                    }
                    this.lefts.clear();
                    this.rights.clear();
                    this.disposables.dispose();
                    oooO0Oo.onComplete();
                    return;
                } else if (z2) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    Object poll = cwbn6pumkk.poll();
                    if (num == LEFT_VALUE) {
                        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(DxDJysLV5r.o0000OO0, (Runnable) null);
                        int i2 = this.leftIndex;
                        this.leftIndex = i2 + 1;
                        this.lefts.put(Integer.valueOf(i2), hISPj7KHQ7);
                        try {
                            Object apply = this.leftEnd.apply(poll);
                            Objects.requireNonNull(apply, "The leftEnd returned a null ObservableSource");
                            OooO0OO oooO0OO = (OooO0OO) apply;
                            ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver = new ObservableGroupJoin$LeftRightEndObserver(this, true, i2);
                            this.disposables.HISPj7KHQ7(observableGroupJoin$LeftRightEndObserver);
                            oooO0OO.subscribe(observableGroupJoin$LeftRightEndObserver);
                            if (this.error.get() != null) {
                                cwbn6pumkk.clear();
                                cancelAll();
                                errorAll(oooO0Oo);
                                return;
                            }
                            try {
                                Object apply2 = this.resultSelector.apply(poll, hISPj7KHQ7);
                                Objects.requireNonNull(apply2, "The resultSelector returned a null value");
                                oooO0Oo.onNext(apply2);
                                for (TRight onNext : this.rights.values()) {
                                    hISPj7KHQ7.onNext(onNext);
                                }
                            } catch (Throwable th) {
                                fail(th, oooO0Oo, cwbn6pumkk);
                                return;
                            }
                        } catch (Throwable th2) {
                            fail(th2, oooO0Oo, cwbn6pumkk);
                            return;
                        }
                    } else if (num == RIGHT_VALUE) {
                        int i3 = this.rightIndex;
                        this.rightIndex = i3 + 1;
                        this.rights.put(Integer.valueOf(i3), poll);
                        try {
                            Object apply3 = this.rightEnd.apply(poll);
                            Objects.requireNonNull(apply3, "The rightEnd returned a null ObservableSource");
                            OooO0OO oooO0OO2 = (OooO0OO) apply3;
                            ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver2 = new ObservableGroupJoin$LeftRightEndObserver(this, false, i3);
                            this.disposables.HISPj7KHQ7(observableGroupJoin$LeftRightEndObserver2);
                            oooO0OO2.subscribe(observableGroupJoin$LeftRightEndObserver2);
                            if (this.error.get() != null) {
                                cwbn6pumkk.clear();
                                cancelAll();
                                errorAll(oooO0Oo);
                                return;
                            }
                            for (HISPj7KHQ7 onNext2 : this.lefts.values()) {
                                onNext2.onNext(poll);
                            }
                        } catch (Throwable th3) {
                            fail(th3, oooO0Oo, cwbn6pumkk);
                            return;
                        }
                    } else if (num == LEFT_CLOSE) {
                        ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver3 = (ObservableGroupJoin$LeftRightEndObserver) poll;
                        HISPj7KHQ7 remove = this.lefts.remove(Integer.valueOf(observableGroupJoin$LeftRightEndObserver3.index));
                        this.disposables.eyd3OXAZgV(observableGroupJoin$LeftRightEndObserver3);
                        if (remove != null) {
                            remove.onComplete();
                        }
                    } else {
                        ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver4 = (ObservableGroupJoin$LeftRightEndObserver) poll;
                        this.rights.remove(Integer.valueOf(observableGroupJoin$LeftRightEndObserver4.index));
                        this.disposables.eyd3OXAZgV(observableGroupJoin$LeftRightEndObserver4);
                    }
                }
            }
            cwbn6pumkk.clear();
        }
    }

    public void errorAll(C8081OooO0Oo oooO0Oo) {
        Throwable eyd3OXAZgV = io.reactivex.rxjava3.internal.util.HISPj7KHQ7.eyd3OXAZgV(this.error);
        for (HISPj7KHQ7 onError : this.lefts.values()) {
            onError.onError(eyd3OXAZgV);
        }
        this.lefts.clear();
        this.rights.clear();
        oooO0Oo.onError(eyd3OXAZgV);
    }

    public void fail(Throwable th, C8081OooO0Oo oooO0Oo, C8140cWbN6pumKk cwbn6pumkk) {
        C3607eyd3OXAZgV.Oooo0OO(th);
        io.reactivex.rxjava3.internal.util.HISPj7KHQ7.HISPj7KHQ7(this.error, th);
        cwbn6pumkk.clear();
        cancelAll();
        errorAll(oooO0Oo);
    }

    public void innerClose(boolean z, ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver) {
        synchronized (this) {
            try {
                this.queue.HISPj7KHQ7(z ? LEFT_CLOSE : RIGHT_CLOSE, observableGroupJoin$LeftRightEndObserver);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        drain();
    }

    public void innerCloseError(Throwable th) {
        if (io.reactivex.rxjava3.internal.util.HISPj7KHQ7.HISPj7KHQ7(this.error, th)) {
            drain();
        } else {
            C8252OooO0OO.OooOo00(th);
        }
    }

    public void innerComplete(ObservableGroupJoin$LeftRightObserver observableGroupJoin$LeftRightObserver) {
        this.disposables.Wja3o2vx62(observableGroupJoin$LeftRightObserver);
        this.active.decrementAndGet();
        drain();
    }

    public void innerError(Throwable th) {
        if (io.reactivex.rxjava3.internal.util.HISPj7KHQ7.HISPj7KHQ7(this.error, th)) {
            this.active.decrementAndGet();
            drain();
            return;
        }
        C8252OooO0OO.OooOo00(th);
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

    public boolean isDisposed() {
        return this.cancelled;
    }
}
