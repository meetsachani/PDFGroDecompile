package io.reactivex.rxjava3.internal.operators.flowable;

import oOOO0O0O.oO0o0o0.C8137HISPj7KHQ7;

final class FlowableRangeLong$RangeConditionalSubscription extends FlowableRangeLong$BaseRangeSubscription {
    private static final long serialVersionUID = 2587302975077663557L;
    final C8137HISPj7KHQ7 downstream;

    public FlowableRangeLong$RangeConditionalSubscription(C8137HISPj7KHQ7 hISPj7KHQ7, long j, long j2) {
        super(j, j2);
        this.downstream = hISPj7KHQ7;
    }

    public void fastPath() {
        long j = this.end;
        C8137HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        long j2 = this.index;
        while (j2 != j) {
            if (!this.cancelled) {
                hISPj7KHQ7.tryOnNext(Long.valueOf(j2));
                j2++;
            } else {
                return;
            }
        }
        if (!this.cancelled) {
            hISPj7KHQ7.onComplete();
        }
    }

    public void slowPath(long j) {
        long j2 = this.end;
        long j3 = this.index;
        C8137HISPj7KHQ7 hISPj7KHQ7 = this.downstream;
        do {
            long j4 = 0;
            while (true) {
                if (j4 == j || j3 == j2) {
                    if (j3 != j2) {
                        j = get();
                        if (j4 == j) {
                            this.index = j3;
                            j = addAndGet(-j4);
                        }
                    } else if (!this.cancelled) {
                        hISPj7KHQ7.onComplete();
                        return;
                    } else {
                        return;
                    }
                } else if (!this.cancelled) {
                    if (hISPj7KHQ7.tryOnNext(Long.valueOf(j3))) {
                        j4++;
                    }
                    j3++;
                } else {
                    return;
                }
            }
        } while (j != 0);
    }
}
