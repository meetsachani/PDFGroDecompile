package io.reactivex.internal.operators.flowable;

import java.util.Iterator;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0Oo00.C7896HISPj7KHQ7;

final class FlowableFromIterable$IteratorConditionalSubscription<T> extends FlowableFromIterable$BaseRangeSubscription<T> {
    private static final long serialVersionUID = -6022804456014692607L;
    final C7896HISPj7KHQ7 downstream;

    public FlowableFromIterable$IteratorConditionalSubscription(C7896HISPj7KHQ7 hISPj7KHQ7, Iterator<? extends T> it2) {
        super(it2);
        this.downstream = hISPj7KHQ7;
    }

    public void fastPath() {
        Iterator<? extends T> it2 = this.f6911it;
        C7896HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        while (!this.cancelled) {
            try {
                Object next = it2.next();
                if (!this.cancelled) {
                    if (next == null) {
                        hISPj7KHQ7.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    hISPj7KHQ7.tryOnNext(next);
                    if (!this.cancelled) {
                        try {
                            if (!it2.hasNext()) {
                                if (!this.cancelled) {
                                    hISPj7KHQ7.onComplete();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            DxDJysLV5r.OooOoo0(th);
                            hISPj7KHQ7.onError(th);
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } catch (Throwable th2) {
                DxDJysLV5r.OooOoo0(th2);
                hISPj7KHQ7.onError(th2);
                return;
            }
        }
    }

    public void slowPath(long j) {
        Iterator<? extends T> it2 = this.f6911it;
        C7896HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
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
                                hISPj7KHQ7.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            boolean tryOnNext = hISPj7KHQ7.tryOnNext(next);
                            if (!this.cancelled) {
                                try {
                                    if (!it2.hasNext()) {
                                        if (!this.cancelled) {
                                            hISPj7KHQ7.onComplete();
                                            return;
                                        }
                                        return;
                                    } else if (tryOnNext) {
                                        j2++;
                                    }
                                } catch (Throwable th) {
                                    DxDJysLV5r.OooOoo0(th);
                                    hISPj7KHQ7.onError(th);
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        DxDJysLV5r.OooOoo0(th2);
                        hISPj7KHQ7.onError(th2);
                        return;
                    }
                } else {
                    return;
                }
            }
        } while (j != 0);
    }
}
