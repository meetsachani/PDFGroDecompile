package io.reactivex.internal.operators.observable;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7870eyd3OXAZgV;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableGroupJoin$GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Wja3o2vx62, eyd3OXAZgV {
    static final Integer LEFT_CLOSE = 3;
    static final Integer LEFT_VALUE = 1;
    static final Integer RIGHT_CLOSE = 4;
    static final Integer RIGHT_VALUE = 2;
    private static final long serialVersionUID = -6071216598687999801L;
    final AtomicInteger active;
    volatile boolean cancelled;
    final HISPj7KHQ7 disposables = new Object();
    final C7781OooO downstream;
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final C7867SJowARcXwM leftEnd;
    int leftIndex;
    final Map<Integer, io.reactivex.subjects.HISPj7KHQ7> lefts = new LinkedHashMap();
    final C7960HISPj7KHQ7 queue = new C7960HISPj7KHQ7(C7778BsUTWEAMAI.o0000OO0);
    final C7870eyd3OXAZgV resultSelector;
    final C7867SJowARcXwM rightEnd;
    int rightIndex;
    final Map<Integer, TRight> rights = new LinkedHashMap();

    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object] */
    public ObservableGroupJoin$GroupJoinDisposable(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM, C7867SJowARcXwM sJowARcXwM2, C7870eyd3OXAZgV eyd3oxazgv) {
        this.downstream = oooO;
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
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            C7781OooO oooO = this.downstream;
            int i = 1;
            while (!this.cancelled) {
                if (this.error.get() != null) {
                    hISPj7KHQ7.clear();
                    cancelAll();
                    errorAll(oooO);
                    return;
                }
                boolean z = this.active.get() == 0;
                Integer num = (Integer) hISPj7KHQ7.poll();
                boolean z2 = num == null;
                if (z && z2) {
                    for (io.reactivex.subjects.HISPj7KHQ7 onComplete : this.lefts.values()) {
                        onComplete.onComplete();
                    }
                    this.lefts.clear();
                    this.rights.clear();
                    this.disposables.dispose();
                    oooO.onComplete();
                    return;
                } else if (z2) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    Object poll = hISPj7KHQ7.poll();
                    if (num == LEFT_VALUE) {
                        io.reactivex.subjects.HISPj7KHQ7 hISPj7KHQ72 = new io.reactivex.subjects.HISPj7KHQ7(C7778BsUTWEAMAI.o0000OO0);
                        int i2 = this.leftIndex;
                        this.leftIndex = i2 + 1;
                        this.lefts.put(Integer.valueOf(i2), hISPj7KHQ72);
                        try {
                            Object apply = this.leftEnd.apply(poll);
                            C7880Wja3o2vx62.Wja3o2vx62(apply, "The leftEnd returned a null ObservableSource");
                            C7789OooO0oo oooO0oo = (C7789OooO0oo) apply;
                            ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver = new ObservableGroupJoin$LeftRightEndObserver(this, true, i2);
                            this.disposables.Wja3o2vx62(observableGroupJoin$LeftRightEndObserver);
                            oooO0oo.subscribe(observableGroupJoin$LeftRightEndObserver);
                            if (this.error.get() != null) {
                                hISPj7KHQ7.clear();
                                cancelAll();
                                errorAll(oooO);
                                return;
                            }
                            try {
                                Object apply2 = this.resultSelector.apply(poll, hISPj7KHQ72);
                                C7880Wja3o2vx62.Wja3o2vx62(apply2, "The resultSelector returned a null value");
                                oooO.onNext(apply2);
                                for (TRight onNext : this.rights.values()) {
                                    hISPj7KHQ72.onNext(onNext);
                                }
                            } catch (Throwable th) {
                                fail(th, oooO, hISPj7KHQ7);
                                return;
                            }
                        } catch (Throwable th2) {
                            fail(th2, oooO, hISPj7KHQ7);
                            return;
                        }
                    } else if (num == RIGHT_VALUE) {
                        int i3 = this.rightIndex;
                        this.rightIndex = i3 + 1;
                        this.rights.put(Integer.valueOf(i3), poll);
                        try {
                            Object apply3 = this.rightEnd.apply(poll);
                            C7880Wja3o2vx62.Wja3o2vx62(apply3, "The rightEnd returned a null ObservableSource");
                            C7789OooO0oo oooO0oo2 = (C7789OooO0oo) apply3;
                            ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver2 = new ObservableGroupJoin$LeftRightEndObserver(this, false, i3);
                            this.disposables.Wja3o2vx62(observableGroupJoin$LeftRightEndObserver2);
                            oooO0oo2.subscribe(observableGroupJoin$LeftRightEndObserver2);
                            if (this.error.get() != null) {
                                hISPj7KHQ7.clear();
                                cancelAll();
                                errorAll(oooO);
                                return;
                            }
                            for (io.reactivex.subjects.HISPj7KHQ7 onNext2 : this.lefts.values()) {
                                onNext2.onNext(poll);
                            }
                        } catch (Throwable th3) {
                            fail(th3, oooO, hISPj7KHQ7);
                            return;
                        }
                    } else if (num == LEFT_CLOSE) {
                        ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver3 = (ObservableGroupJoin$LeftRightEndObserver) poll;
                        io.reactivex.subjects.HISPj7KHQ7 remove = this.lefts.remove(Integer.valueOf(observableGroupJoin$LeftRightEndObserver3.index));
                        this.disposables.HISPj7KHQ7(observableGroupJoin$LeftRightEndObserver3);
                        if (remove != null) {
                            remove.onComplete();
                        }
                    } else if (num == RIGHT_CLOSE) {
                        ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver4 = (ObservableGroupJoin$LeftRightEndObserver) poll;
                        this.rights.remove(Integer.valueOf(observableGroupJoin$LeftRightEndObserver4.index));
                        this.disposables.HISPj7KHQ7(observableGroupJoin$LeftRightEndObserver4);
                    }
                }
            }
            hISPj7KHQ7.clear();
        }
    }

    public void errorAll(C7781OooO oooO) {
        Throwable Wja3o2vx62 = io.reactivex.internal.util.HISPj7KHQ7.Wja3o2vx62(this.error);
        for (io.reactivex.subjects.HISPj7KHQ7 onError : this.lefts.values()) {
            onError.onError(Wja3o2vx62);
        }
        this.lefts.clear();
        this.rights.clear();
        oooO.onError(Wja3o2vx62);
    }

    public void fail(Throwable th, C7781OooO oooO, C7960HISPj7KHQ7 hISPj7KHQ7) {
        DxDJysLV5r.OooOoo0(th);
        io.reactivex.internal.util.HISPj7KHQ7.HISPj7KHQ7(this.error, th);
        hISPj7KHQ7.clear();
        cancelAll();
        errorAll(oooO);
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
        if (io.reactivex.internal.util.HISPj7KHQ7.HISPj7KHQ7(this.error, th)) {
            drain();
        } else {
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void innerComplete(ObservableGroupJoin$LeftRightObserver observableGroupJoin$LeftRightObserver) {
        this.disposables.eyd3OXAZgV(observableGroupJoin$LeftRightObserver);
        this.active.decrementAndGet();
        drain();
    }

    public void innerError(Throwable th) {
        if (io.reactivex.internal.util.HISPj7KHQ7.HISPj7KHQ7(this.error, th)) {
            this.active.decrementAndGet();
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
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
