package io.reactivex.rxjava3.internal.operators.flowable;

import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableRangeLong$RangeSubscription extends FlowableRangeLong$BaseRangeSubscription {
    private static final long serialVersionUID = 2587302975077663557L;
    final eyd3OXAZgV downstream;

    public FlowableRangeLong$RangeSubscription(eyd3OXAZgV eyd3oxazgv, long j, long j2) {
        super(j, j2);
        this.downstream = eyd3oxazgv;
    }

    public void fastPath() {
        long j = this.end;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        long j2 = this.index;
        while (j2 != j) {
            if (!this.cancelled) {
                eyd3oxazgv.onNext(Long.valueOf(j2));
                j2++;
            } else {
                return;
            }
        }
        if (!this.cancelled) {
            eyd3oxazgv.onComplete();
        }
    }

    public void slowPath(long j) {
        long j2 = this.end;
        long j3 = this.index;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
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
                        eyd3oxazgv.onComplete();
                        return;
                    } else {
                        return;
                    }
                } else if (!this.cancelled) {
                    eyd3oxazgv.onNext(Long.valueOf(j3));
                    j4++;
                    j3++;
                } else {
                    return;
                }
            }
        } while (j != 0);
    }
}
