package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7863DxDJysLV5r;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableSequenceEqual$EqualCoordinator<T> extends AtomicInteger implements Wja3o2vx62 {
    private static final long serialVersionUID = -6178010334400373240L;
    volatile boolean cancelled;
    final C7863DxDJysLV5r comparer;
    final C7781OooO downstream;
    final C7789OooO0oo first;
    final R7N8DF4OVS[] observers;
    final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
    final C7789OooO0oo second;
    T v1;
    T v2;

    public ObservableSequenceEqual$EqualCoordinator(C7781OooO oooO, int i, C7789OooO0oo oooO0oo, C7789OooO0oo oooO0oo2, C7863DxDJysLV5r dxDJysLV5r) {
        this.downstream = oooO;
        this.first = oooO0oo;
        this.second = oooO0oo2;
        R7N8DF4OVS[] r7n8df4ovsArr = new R7N8DF4OVS[2];
        this.observers = r7n8df4ovsArr;
        r7n8df4ovsArr[0] = new R7N8DF4OVS(this, 0, i);
        r7n8df4ovsArr[1] = new R7N8DF4OVS(this, 1, i);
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
                R7N8DF4OVS[] r7n8df4ovsArr = this.observers;
                r7n8df4ovsArr[0].o0000OO.clear();
                r7n8df4ovsArr[1].o0000OO.clear();
            }
        }
    }

    public void drain() {
        Throwable th;
        Throwable th2;
        if (getAndIncrement() == 0) {
            R7N8DF4OVS[] r7n8df4ovsArr = this.observers;
            R7N8DF4OVS r7n8df4ovs = r7n8df4ovsArr[0];
            C7960HISPj7KHQ7 hISPj7KHQ7 = r7n8df4ovs.o0000OO;
            R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovsArr[1];
            C7960HISPj7KHQ7 hISPj7KHQ72 = r7n8df4ovs2.o0000OO;
            int i = 1;
            while (!this.cancelled) {
                boolean z = r7n8df4ovs.o0000OOo;
                if (!z || (th2 = r7n8df4ovs.o0000Oo0) == null) {
                    boolean z2 = r7n8df4ovs2.o0000OOo;
                    if (!z2 || (th = r7n8df4ovs2.o0000Oo0) == null) {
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
                            this.downstream.onNext(Boolean.TRUE);
                            this.downstream.onComplete();
                            return;
                        } else if (!z || !z2 || z3 == z4) {
                            if (!z3 && !z4) {
                                try {
                                    C7863DxDJysLV5r dxDJysLV5r = this.comparer;
                                    T t2 = this.v1;
                                    ((C7880Wja3o2vx62) dxDJysLV5r).getClass();
                                    if (!C7880Wja3o2vx62.HISPj7KHQ7(t2, t)) {
                                        cancel(hISPj7KHQ7, hISPj7KHQ72);
                                        this.downstream.onNext(Boolean.FALSE);
                                        this.downstream.onComplete();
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
                            this.downstream.onNext(Boolean.FALSE);
                            this.downstream.onComplete();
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
        R7N8DF4OVS[] r7n8df4ovsArr = this.observers;
        this.first.subscribe(r7n8df4ovsArr[0]);
        this.second.subscribe(r7n8df4ovsArr[1]);
    }
}
