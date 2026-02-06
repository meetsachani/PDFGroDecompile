package io.reactivex.rxjava3.internal.jdk8;

import java.util.Iterator;
import java.util.Objects;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o0o0.C8137HISPj7KHQ7;

final class FlowableFromStream$StreamConditionalSubscription<T> extends FlowableFromStream$AbstractStreamSubscription<T> {
    private static final long serialVersionUID = -9082954702547571853L;
    final C8137HISPj7KHQ7 downstream;

    public FlowableFromStream$StreamConditionalSubscription(C8137HISPj7KHQ7 hISPj7KHQ7, Iterator<T> it2, AutoCloseable autoCloseable) {
        super(it2, autoCloseable);
        this.downstream = hISPj7KHQ7;
    }

    public void run(long j) {
        Iterator<T> it2 = this.iterator;
        C8137HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        long j2 = 0;
        while (!this.cancelled) {
            try {
                T next = it2.next();
                Objects.requireNonNull(next, "The Stream's Iterator returned a null value");
                if (hISPj7KHQ7.tryOnNext(next)) {
                    j2++;
                }
                if (this.cancelled) {
                    continue;
                } else {
                    try {
                        if (!it2.hasNext()) {
                            hISPj7KHQ7.onComplete();
                            this.cancelled = true;
                        } else if (j2 != j) {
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
                    } catch (Throwable th) {
                        C3607eyd3OXAZgV.Oooo0OO(th);
                        hISPj7KHQ7.onError(th);
                        this.cancelled = true;
                    }
                }
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                hISPj7KHQ7.onError(th2);
                this.cancelled = true;
            }
        }
        clear();
    }
}
