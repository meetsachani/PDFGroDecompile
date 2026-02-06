package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;

final class ObservableRange$RangeDisposable extends BasicIntQueueDisposable<Integer> {
    private static final long serialVersionUID = 396518478098735504L;
    final C8081OooO0Oo downstream;
    final long end;
    boolean fused;
    long index;

    public ObservableRange$RangeDisposable(C8081OooO0Oo oooO0Oo, long j, long j2) {
        this.downstream = oooO0Oo;
        this.index = j;
        this.end = j2;
    }

    public void clear() {
        this.index = this.end;
        lazySet(1);
    }

    public void dispose() {
        set(1);
    }

    public boolean isDisposed() {
        return get() != 0;
    }

    public boolean isEmpty() {
        return this.index == this.end;
    }

    public int requestFusion(int i) {
        if ((i & 1) == 0) {
            return 0;
        }
        this.fused = true;
        return 1;
    }

    public void run() {
        if (!this.fused) {
            C8081OooO0Oo oooO0Oo = this.downstream;
            long j = this.end;
            for (long j2 = this.index; j2 != j && get() == 0; j2++) {
                oooO0Oo.onNext(Integer.valueOf((int) j2));
            }
            if (get() == 0) {
                lazySet(1);
                oooO0Oo.onComplete();
            }
        }
    }

    public Integer poll() {
        long j = this.index;
        if (j != this.end) {
            this.index = 1 + j;
            return Integer.valueOf((int) j);
        }
        lazySet(1);
        return null;
    }
}
