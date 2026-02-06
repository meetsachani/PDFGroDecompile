package io.reactivex.rxjava3.internal.jdk8;

import java.util.Iterator;
import java.util.Objects;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableFromStream$StreamSubscription<T> extends FlowableFromStream$AbstractStreamSubscription<T> {
    private static final long serialVersionUID = -9082954702547571853L;
    final eyd3OXAZgV downstream;

    public FlowableFromStream$StreamSubscription(eyd3OXAZgV eyd3oxazgv, Iterator<T> it2, AutoCloseable autoCloseable) {
        super(it2, autoCloseable);
        this.downstream = eyd3oxazgv;
    }

    public void run(long j) {
        Iterator<T> it2 = this.iterator;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        long j2 = 0;
        while (!this.cancelled) {
            try {
                T next = it2.next();
                Objects.requireNonNull(next, "The Stream's Iterator returned a null value");
                eyd3oxazgv.onNext(next);
                if (this.cancelled) {
                    continue;
                } else {
                    try {
                        if (!it2.hasNext()) {
                            eyd3oxazgv.onComplete();
                            this.cancelled = true;
                        } else {
                            j2++;
                            if (j2 != j) {
                                continue;
                            } else {
                                j = get();
                                if (j2 != j) {
                                    continue;
                                } else if (!compareAndSet(j, 0)) {
                                    j = get();
                                } else {
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        C3607eyd3OXAZgV.Oooo0OO(th);
                        eyd3oxazgv.onError(th);
                        this.cancelled = true;
                    }
                }
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                eyd3oxazgv.onError(th2);
                this.cancelled = true;
            }
        }
        clear();
    }
}
