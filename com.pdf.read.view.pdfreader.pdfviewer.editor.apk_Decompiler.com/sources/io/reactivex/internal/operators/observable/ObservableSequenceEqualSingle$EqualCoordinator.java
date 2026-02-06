package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7863DxDJysLV5r;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableSequenceEqualSingle$EqualCoordinator<T> extends AtomicInteger implements Wja3o2vx62 {
    private static final long serialVersionUID = -6178010334400373240L;
    volatile boolean cancelled;
    final C7863DxDJysLV5r comparer;
    final C7796OooOOOo downstream;
    final C7789OooO0oo first;
    final cWbN6pumKk[] observers;
    final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
    final C7789OooO0oo second;
    T v1;
    T v2;

    public ObservableSequenceEqualSingle$EqualCoordinator(C7796OooOOOo oooOOOo, int i, C7789OooO0oo oooO0oo, C7789OooO0oo oooO0oo2, C7863DxDJysLV5r dxDJysLV5r) {
        this.downstream = oooOOOo;
        this.first = oooO0oo;
        this.second = oooO0oo2;
        cWbN6pumKk[] cwbn6pumkkArr = new cWbN6pumKk[2];
        this.observers = cwbn6pumkkArr;
        cwbn6pumkkArr[0] = new cWbN6pumKk(this, 0, i);
        cwbn6pumkkArr[1] = new cWbN6pumKk(this, 1, i);
    }

    public void cancel(C7960HISPj7KHQ7 hISPj7KHQ7, C7960HISPj7KHQ7 hISPj7KHQ72) {
        this.cancelled = true;
        hISPj7KHQ7.clear();
        hISPj7KHQ72.clear();
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.resources.dispose();
            if (getAndIncrement() == 0) {
                cWbN6pumKk[] cwbn6pumkkArr = this.observers;
                cwbn6pumkkArr[0].o0000OO.clear();
                cwbn6pumkkArr[1].o0000OO.clear();
            }
        }
    }

    public void drain() {
        Throwable th;
        Throwable th2;
        if (getAndIncrement() == 0) {
            cWbN6pumKk[] cwbn6pumkkArr = this.observers;
            cWbN6pumKk cwbn6pumkk = cwbn6pumkkArr[0];
            C7960HISPj7KHQ7 hISPj7KHQ7 = cwbn6pumkk.o0000OO;
            cWbN6pumKk cwbn6pumkk2 = cwbn6pumkkArr[1];
            C7960HISPj7KHQ7 hISPj7KHQ72 = cwbn6pumkk2.o0000OO;
            int i = 1;
            while (!this.cancelled) {
                boolean z = cwbn6pumkk.o0000OOo;
                if (!z || (th2 = cwbn6pumkk.o0000Oo0) == null) {
                    boolean z2 = cwbn6pumkk2.o0000OOo;
                    if (!z2 || (th = cwbn6pumkk2.o0000Oo0) == null) {
                        if (this.v1 == null) {
                            this.v1 = hISPj7KHQ7.poll();
                        }
                        boolean z3 = this.v1 == null;
                        if (this.v2 == null) {
                            this.v2 = hISPj7KHQ72.poll();
                        }
                        T t = this.v2;
                        boolean z4 = t == null;
                        if (z && z2 && z3 && z4) {
                            this.downstream.onSuccess(Boolean.TRUE);
                            return;
                        } else if (!z || !z2 || z3 == z4) {
                            if (!z3 && !z4) {
                                try {
                                    C7863DxDJysLV5r dxDJysLV5r = this.comparer;
                                    T t2 = this.v1;
                                    ((C7880Wja3o2vx62) dxDJysLV5r).getClass();
                                    if (!C7880Wja3o2vx62.HISPj7KHQ7(t2, t)) {
                                        cancel(hISPj7KHQ7, hISPj7KHQ72);
                                        this.downstream.onSuccess(Boolean.FALSE);
                                        return;
                                    }
                                    this.v1 = null;
                                    this.v2 = null;
                                } catch (Throwable th3) {
                                    DxDJysLV5r.OooOoo0(th3);
                                    cancel(hISPj7KHQ7, hISPj7KHQ72);
                                    this.downstream.onError(th3);
                                    return;
                                }
                            }
                            if ((z3 || z4) && (i = addAndGet(-i)) == 0) {
                                return;
                            }
                        } else {
                            cancel(hISPj7KHQ7, hISPj7KHQ72);
                            this.downstream.onSuccess(Boolean.FALSE);
                            return;
                        }
                    } else {
                        cancel(hISPj7KHQ7, hISPj7KHQ72);
                        this.downstream.onError(th);
                        return;
                    }
                } else {
                    cancel(hISPj7KHQ7, hISPj7KHQ72);
                    this.downstream.onError(th2);
                    return;
                }
            }
            hISPj7KHQ7.clear();
            hISPj7KHQ72.clear();
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public boolean setDisposable(Wja3o2vx62 wja3o2vx62, int i) {
        return this.resources.setResource(i, wja3o2vx62);
    }

    public void subscribe() {
        cWbN6pumKk[] cwbn6pumkkArr = this.observers;
        this.first.subscribe(cwbn6pumkkArr[0]);
        this.second.subscribe(cwbn6pumkkArr[1]);
    }
}
