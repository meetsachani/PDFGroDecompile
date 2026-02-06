package io.reactivex.rxjava3.internal.operators.flowable;

import oOOO0O0O.oO0o0o0.C8137HISPj7KHQ7;

final class FlowableRange$RangeConditionalSubscription extends FlowableRange$BaseRangeSubscription {
    private static final long serialVersionUID = 2587302975077663557L;
    final C8137HISPj7KHQ7 downstream;

    public FlowableRange$RangeConditionalSubscription(C8137HISPj7KHQ7 hISPj7KHQ7, int i, int i2) {
        super(i, i2);
        this.downstream = hISPj7KHQ7;
    }

    public void fastPath() {
        int i = this.end;
        C8137HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        int i2 = this.index;
        while (i2 != i) {
            if (!this.cancelled) {
                hISPj7KHQ7.tryOnNext(Integer.valueOf(i2));
                i2++;
            } else {
                return;
            }
        }
        if (!this.cancelled) {
            hISPj7KHQ7.onComplete();
        }
    }

    public void slowPath(long j) {
        int i = this.end;
        int i2 = this.index;
        C8137HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == j || i2 == i) {
                    if (i2 != i) {
                        j = get();
                        if (j2 == j) {
                            this.index = i2;
                            j = addAndGet(-j2);
                        }
                    } else if (!this.cancelled) {
                        hISPj7KHQ7.onComplete();
                        return;
                    } else {
                        return;
                    }
                } else if (!this.cancelled) {
                    if (hISPj7KHQ7.tryOnNext(Integer.valueOf(i2))) {
                        j2++;
                    }
                    i2++;
                } else {
                    return;
                }
            }
        } while (j != 0);
    }
}
