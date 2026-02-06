package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.Iterator;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableFromIterable$IteratorSubscription<T> extends FlowableFromIterable$BaseRangeSubscription<T> {
    private static final long serialVersionUID = -6022804456014692607L;
    final eyd3OXAZgV downstream;

    public FlowableFromIterable$IteratorSubscription(eyd3OXAZgV eyd3oxazgv, Iterator<? extends T> it2) {
        super(it2);
        this.downstream = eyd3oxazgv;
    }

    public void fastPath() {
        Iterator<? extends T> it2 = this.iterator;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        while (!this.cancelled) {
            try {
                Object next = it2.next();
                if (!this.cancelled) {
                    if (next == null) {
                        eyd3oxazgv.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    eyd3oxazgv.onNext(next);
                    if (!this.cancelled) {
                        try {
                            if (!it2.hasNext()) {
                                if (!this.cancelled) {
                                    eyd3oxazgv.onComplete();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            C3607eyd3OXAZgV.Oooo0OO(th);
                            eyd3oxazgv.onError(th);
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                eyd3oxazgv.onError(th2);
                return;
            }
        }
    }

    public void slowPath(long j) {
        Iterator<? extends T> it2 = this.iterator;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == j) {
                    j = get();
                    if (j2 == j) {
                        j = addAndGet(-j2);
                    }
                } else if (!this.cancelled) {
                    try {
                        Object next = it2.next();
                        if (!this.cancelled) {
                            if (next == null) {
                                eyd3oxazgv.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            eyd3oxazgv.onNext(next);
                            if (!this.cancelled) {
                                try {
                                    if (it2.hasNext()) {
                                        j2++;
                                    } else if (!this.cancelled) {
                                        eyd3oxazgv.onComplete();
                                        return;
                                    } else {
                                        return;
                                    }
                                } catch (Throwable th) {
                                    C3607eyd3OXAZgV.Oooo0OO(th);
                                    eyd3oxazgv.onError(th);
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        C3607eyd3OXAZgV.Oooo0OO(th2);
                        eyd3oxazgv.onError(th2);
                        return;
                    }
                } else {
                    return;
                }
            }
        } while (j != 0);
    }
}
