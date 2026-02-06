package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.eyd3OXAZgV;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0o0O00.C8096eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableGenerate$GeneratorSubscription<T, S> extends AtomicLong implements eyd3OXAZgV, DxDJysLV5r {
    private static final long serialVersionUID = 7565982551505011832L;
    volatile boolean cancelled;
    final C8095cWbN6pumKk disposeState;
    final oOOO0O0O.oOOOOOoo.eyd3OXAZgV downstream;
    final C8096eyd3OXAZgV generator;
    boolean hasNext;
    S state;
    boolean terminate;

    public FlowableGenerate$GeneratorSubscription(oOOO0O0O.oOOOOOoo.eyd3OXAZgV eyd3oxazgv, C8096eyd3OXAZgV eyd3oxazgv2, C8095cWbN6pumKk cwbn6pumkk, S s) {
        this.downstream = eyd3oxazgv;
        this.generator = eyd3oxazgv2;
        this.disposeState = cwbn6pumkk;
        this.state = s;
    }

    private void dispose(S s) {
        try {
            this.disposeState.accept(s);
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            C8252OooO0OO.OooOo00(th);
        }
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            if (C3595DxDJysLV5r.OooO0OO(this, 1) == 0) {
                S s = this.state;
                this.state = null;
                dispose(s);
            }
        }
    }

    public void onComplete() {
        if (!this.terminate) {
            this.terminate = true;
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (this.terminate) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        if (th == null) {
            th = HISPj7KHQ7.Wja3o2vx62("onError called with a null Throwable.");
        }
        this.terminate = true;
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (this.terminate) {
            return;
        }
        if (this.hasNext) {
            onError(new IllegalStateException("onNext already called in this generate turn"));
        } else if (t == null) {
            onError(HISPj7KHQ7.Wja3o2vx62("onNext called with a null value."));
        } else {
            this.hasNext = true;
            this.downstream.onNext(t);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j) && C3595DxDJysLV5r.OooO0OO(this, j) == 0) {
            S s = this.state;
            C8096eyd3OXAZgV eyd3oxazgv = this.generator;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        j = get();
                        if (j2 == j) {
                            this.state = s;
                            j = addAndGet(-j2);
                        }
                    } else if (this.cancelled) {
                        this.state = null;
                        dispose(s);
                        return;
                    } else {
                        this.hasNext = false;
                        try {
                            s = eyd3oxazgv.apply(s, this);
                            if (this.terminate) {
                                this.cancelled = true;
                                this.state = null;
                                dispose(s);
                                return;
                            }
                            j2++;
                        } catch (Throwable th) {
                            C3607eyd3OXAZgV.Oooo0OO(th);
                            this.cancelled = true;
                            this.state = null;
                            onError(th);
                            dispose(s);
                            return;
                        }
                    }
                }
            } while (j != 0);
        }
    }
}
