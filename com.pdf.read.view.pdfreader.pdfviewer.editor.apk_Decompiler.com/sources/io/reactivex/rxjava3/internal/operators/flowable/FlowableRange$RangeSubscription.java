package io.reactivex.rxjava3.internal.operators.flowable;

import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableRange$RangeSubscription extends FlowableRange$BaseRangeSubscription {
    private static final long serialVersionUID = 2587302975077663557L;
    final eyd3OXAZgV downstream;

    public FlowableRange$RangeSubscription(eyd3OXAZgV eyd3oxazgv, int i, int i2) {
        super(i, i2);
        this.downstream = eyd3oxazgv;
    }

    public void fastPath() {
        int i = this.end;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        int i2 = this.index;
        while (i2 != i) {
            if (!this.cancelled) {
                eyd3oxazgv.onNext(Integer.valueOf(i2));
                i2++;
            } else {
                return;
            }
        }
        if (!this.cancelled) {
            eyd3oxazgv.onComplete();
        }
    }

    public void slowPath(long j) {
        int i = this.end;
        int i2 = this.index;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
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
                        eyd3oxazgv.onComplete();
                        return;
                    } else {
                        return;
                    }
                } else if (!this.cancelled) {
                    eyd3oxazgv.onNext(Integer.valueOf(i2));
                    j2++;
                    i2++;
                } else {
                    return;
                }
            }
        } while (j != 0);
    }
}
