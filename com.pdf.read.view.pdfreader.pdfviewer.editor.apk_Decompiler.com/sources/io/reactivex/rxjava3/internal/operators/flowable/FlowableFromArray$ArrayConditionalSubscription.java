package io.reactivex.rxjava3.internal.operators.flowable;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0o0o0.C8137HISPj7KHQ7;

final class FlowableFromArray$ArrayConditionalSubscription<T> extends FlowableFromArray$BaseArraySubscription<T> {
    private static final long serialVersionUID = 2587302975077663557L;
    final C8137HISPj7KHQ7 downstream;

    public FlowableFromArray$ArrayConditionalSubscription(C8137HISPj7KHQ7 hISPj7KHQ7, T[] tArr) {
        super(tArr);
        this.downstream = hISPj7KHQ7;
    }

    public void fastPath() {
        T[] tArr = this.array;
        int length = tArr.length;
        C8137HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        int i = this.index;
        while (i != length) {
            if (!this.cancelled) {
                T t = tArr[i];
                if (t == null) {
                    hISPj7KHQ7.onError(new NullPointerException(OooOOO0.SJowARcXwM("The element at index ", i, " is null")));
                    return;
                } else {
                    hISPj7KHQ7.tryOnNext(t);
                    i++;
                }
            } else {
                return;
            }
        }
        if (!this.cancelled) {
            hISPj7KHQ7.onComplete();
        }
    }

    public void slowPath(long j) {
        T[] tArr = this.array;
        int length = tArr.length;
        int i = this.index;
        C8137HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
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
                        hISPj7KHQ7.onComplete();
                        return;
                    } else {
                        return;
                    }
                } else if (!this.cancelled) {
                    T t = tArr[i];
                    if (t == null) {
                        hISPj7KHQ7.onError(new NullPointerException(OooOOO0.SJowARcXwM("The element at index ", i, " is null")));
                        return;
                    }
                    if (hISPj7KHQ7.tryOnNext(t)) {
                        j2++;
                    }
                    i++;
                } else {
                    return;
                }
            }
        } while (j != 0);
    }
}
