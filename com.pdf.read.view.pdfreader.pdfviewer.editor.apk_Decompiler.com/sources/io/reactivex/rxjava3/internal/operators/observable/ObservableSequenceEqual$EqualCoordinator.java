package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.ArrayCompositeDisposable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O0.C8089HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8091DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableSequenceEqual$EqualCoordinator<T> extends AtomicInteger implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = -6178010334400373240L;
    volatile boolean cancelled;
    final C8091DxDJysLV5r comparer;
    final C8081OooO0Oo downstream;
    final OooO0OO first;
    final BsUTWEAMAI[] observers;
    final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
    final OooO0OO second;
    T v1;
    T v2;

    public ObservableSequenceEqual$EqualCoordinator(C8081OooO0Oo oooO0Oo, int i, OooO0OO oooO0OO, OooO0OO oooO0OO2, C8091DxDJysLV5r dxDJysLV5r) {
        this.downstream = oooO0Oo;
        this.first = oooO0OO;
        this.second = oooO0OO2;
        BsUTWEAMAI[] bsUTWEAMAIArr = new BsUTWEAMAI[2];
        this.observers = bsUTWEAMAIArr;
        bsUTWEAMAIArr[0] = new BsUTWEAMAI(this, 0, i);
        bsUTWEAMAIArr[1] = new BsUTWEAMAI(this, 1, i);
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
                BsUTWEAMAI[] bsUTWEAMAIArr = this.observers;
                bsUTWEAMAIArr[0].o0000OO.clear();
                bsUTWEAMAIArr[1].o0000OO.clear();
            }
        }
    }

    public void drain() {
        Throwable th;
        Throwable th2;
        if (getAndIncrement() == 0) {
            BsUTWEAMAI[] bsUTWEAMAIArr = this.observers;
            BsUTWEAMAI bsUTWEAMAI = bsUTWEAMAIArr[0];
            C8140cWbN6pumKk cwbn6pumkk = bsUTWEAMAI.o0000OO;
            BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAIArr[1];
            C8140cWbN6pumKk cwbn6pumkk2 = bsUTWEAMAI2.o0000OO;
            int i = 1;
            while (!this.cancelled) {
                boolean z = bsUTWEAMAI.o0000OOo;
                if (!z || (th2 = bsUTWEAMAI.o0000Oo0) == null) {
                    boolean z2 = bsUTWEAMAI2.o0000OOo;
                    if (!z2 || (th = bsUTWEAMAI2.o0000Oo0) == null) {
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
                            this.downstream.onNext(Boolean.TRUE);
                            this.downstream.onComplete();
                            return;
                        } else if (!z || !z2 || z3 == z4) {
                            if (!z3 && !z4) {
                                try {
                                    C8091DxDJysLV5r dxDJysLV5r = this.comparer;
                                    T t2 = this.v1;
                                    ((C8089HISPj7KHQ7) dxDJysLV5r).getClass();
                                    if (!Objects.equals(t2, t)) {
                                        cancel(cwbn6pumkk, cwbn6pumkk2);
                                        this.downstream.onNext(Boolean.FALSE);
                                        this.downstream.onComplete();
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
                            this.downstream.onNext(Boolean.FALSE);
                            this.downstream.onComplete();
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
        BsUTWEAMAI[] bsUTWEAMAIArr = this.observers;
        this.first.subscribe(bsUTWEAMAIArr[0]);
        this.second.subscribe(bsUTWEAMAIArr[1]);
    }
}
