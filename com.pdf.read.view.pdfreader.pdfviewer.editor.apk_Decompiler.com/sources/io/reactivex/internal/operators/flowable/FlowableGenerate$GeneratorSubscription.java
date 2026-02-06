package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7779DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0OOo0.C7870eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableGenerate$GeneratorSubscription<T, S> extends AtomicLong implements C7779DxDJysLV5r, DxDJysLV5r {
    private static final long serialVersionUID = 7565982551505011832L;
    volatile boolean cancelled;
    final C7869cWbN6pumKk disposeState;
    final eyd3OXAZgV downstream;
    final C7870eyd3OXAZgV generator;
    boolean hasNext;
    S state;
    boolean terminate;

    public FlowableGenerate$GeneratorSubscription(eyd3OXAZgV eyd3oxazgv, C7870eyd3OXAZgV eyd3oxazgv2, C7869cWbN6pumKk cwbn6pumkk, S s) {
        this.downstream = eyd3oxazgv;
        this.generator = eyd3oxazgv2;
        this.disposeState = cwbn6pumkk;
        this.state = s;
    }

    private void dispose(S s) {
        try {
            this.disposeState.accept(s);
        } catch (Throwable th) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
        }
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            if (C4651Wja3o2vx62.SJowARcXwM(this, 1) == 0) {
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
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            return;
        }
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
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
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        } else {
            this.hasNext = true;
            this.downstream.onNext(t);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j) && C4651Wja3o2vx62.SJowARcXwM(this, j) == 0) {
            S s = this.state;
            C7870eyd3OXAZgV eyd3oxazgv = this.generator;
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
                            oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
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
