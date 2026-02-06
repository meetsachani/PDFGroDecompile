package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.ArrayCompositeDisposable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O0.C8089HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8091DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableSequenceEqualSingle$EqualCoordinator<T> extends AtomicInteger implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = -6178010334400373240L;
    volatile boolean cancelled;
    final C8091DxDJysLV5r comparer;
    final C8083OooO0oO downstream;
    final OooO0OO first;
    final R7N8DF4OVS[] observers;
    final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
    final OooO0OO second;
    T v1;
    T v2;

    public ObservableSequenceEqualSingle$EqualCoordinator(C8083OooO0oO oooO0oO, int i, OooO0OO oooO0OO, OooO0OO oooO0OO2, C8091DxDJysLV5r dxDJysLV5r) {
        this.downstream = oooO0oO;
        this.first = oooO0OO;
        this.second = oooO0OO2;
        R7N8DF4OVS[] r7n8df4ovsArr = new R7N8DF4OVS[2];
        this.observers = r7n8df4ovsArr;
        r7n8df4ovsArr[0] = new R7N8DF4OVS(this, 0, i);
        r7n8df4ovsArr[1] = new R7N8DF4OVS(this, 1, i);
    }

    public void cancel(C8140cWbN6pumKk cwbn6pumkk, C8140cWbN6pumKk cwbn6pumkk2) {
        this.cancelled = true;
        cwbn6pumkk.clear();
        cwbn6pumkk2.clear();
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
            C8140cWbN6pumKk cwbn6pumkk = r7n8df4ovs.o0000OO;
            R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovsArr[1];
            C8140cWbN6pumKk cwbn6pumkk2 = r7n8df4ovs2.o0000OO;
            int i = 1;
            while (!this.cancelled) {
                boolean z = r7n8df4ovs.o0000OOo;
                if (!z || (th2 = r7n8df4ovs.o0000Oo0) == null) {
                    boolean z2 = r7n8df4ovs2.o0000OOo;
                    if (!z2 || (th = r7n8df4ovs2.o0000Oo0) == null) {
                        if (this.v1 == null) {
                            this.v1 = cwbn6pumkk.poll();
                        }
                        boolean z3 = this.v1 == null;
                        if (this.v2 == null) {
                            this.v2 = cwbn6pumkk2.poll();
                        }
                        T t = this.v2;
                        boolean z4 = t == null;
                        if (z && z2 && z3 && z4) {
                            this.downstream.onSuccess(Boolean.TRUE);
                            return;
                        } else if (!z || !z2 || z3 == z4) {
                            if (!z3 && !z4) {
                                try {
                                    C8091DxDJysLV5r dxDJysLV5r = this.comparer;
                                    T t2 = this.v1;
                                    ((C8089HISPj7KHQ7) dxDJysLV5r).getClass();
                                    if (!Objects.equals(t2, t)) {
                                        cancel(cwbn6pumkk, cwbn6pumkk2);
                                        this.downstream.onSuccess(Boolean.FALSE);
                                        return;
                                    }
                                    this.v1 = null;
                                    this.v2 = null;
                                } catch (Throwable th3) {
                                    C3607eyd3OXAZgV.Oooo0OO(th3);
                                    cancel(cwbn6pumkk, cwbn6pumkk2);
                                    this.downstream.onError(th3);
                                    return;
                                }
                            }
                            if ((z3 || z4) && (i = addAndGet(-i)) == 0) {
                                return;
                            }
                        } else {
                            cancel(cwbn6pumkk, cwbn6pumkk2);
                            this.downstream.onSuccess(Boolean.FALSE);
                            return;
                        }
                    } else {
                        cancel(cwbn6pumkk, cwbn6pumkk2);
                        this.downstream.onError(th);
                        return;
                    }
                } else {
                    cancel(cwbn6pumkk, cwbn6pumkk2);
                    this.downstream.onError(th2);
                    return;
                }
            }
            cwbn6pumkk.clear();
            cwbn6pumkk2.clear();
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public boolean setDisposable(C9997Wja3o2vx62 wja3o2vx62, int i) {
        return this.resources.setResource(i, wja3o2vx62);
    }

    public void subscribe() {
        R7N8DF4OVS[] r7n8df4ovsArr = this.observers;
        this.first.subscribe(r7n8df4ovsArr[0]);
        this.second.subscribe(r7n8df4ovsArr[1]);
    }
}
