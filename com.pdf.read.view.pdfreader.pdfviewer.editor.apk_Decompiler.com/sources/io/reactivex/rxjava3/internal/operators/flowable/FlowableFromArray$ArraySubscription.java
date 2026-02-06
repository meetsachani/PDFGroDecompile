package io.reactivex.rxjava3.internal.operators.flowable;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableFromArray$ArraySubscription<T> extends FlowableFromArray$BaseArraySubscription<T> {
    private static final long serialVersionUID = 2587302975077663557L;
    final eyd3OXAZgV downstream;

    public FlowableFromArray$ArraySubscription(eyd3OXAZgV eyd3oxazgv, T[] tArr) {
        super(tArr);
        this.downstream = eyd3oxazgv;
    }

    public void fastPath() {
        T[] tArr = this.array;
        int length = tArr.length;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        int i = this.index;
        while (i != length) {
            if (!this.cancelled) {
                T t = tArr[i];
                if (t == null) {
                    eyd3oxazgv.onError(new NullPointerException(OooOOO0.SJowARcXwM("The element at index ", i, " is null")));
                    return;
                } else {
                    eyd3oxazgv.onNext(t);
                    i++;
                }
            } else {
                return;
            }
        }
        if (!this.cancelled) {
            eyd3oxazgv.onComplete();
        }
    }

    public void slowPath(long j) {
        T[] tArr = this.array;
        int length = tArr.length;
        int i = this.index;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == j || i == length) {
                    if (i != length) {
                        j = get();
                        if (j2 == j) {
                            this.index = i;
                            j = addAndGet(-j2);
                        }
                    } else if (!this.cancelled) {
                        eyd3oxazgv.onComplete();
                        return;
                    } else {
                        return;
                    }
                } else if (!this.cancelled) {
                    T t = tArr[i];
                    if (t == null) {
                        eyd3oxazgv.onError(new NullPointerException(OooOOO0.SJowARcXwM("The element at index ", i, " is null")));
                        return;
                    }
                    eyd3oxazgv.onNext(t);
                    j2++;
                    i++;
                } else {
                    return;
                }
            }
        } while (j != 0);
    }
}
