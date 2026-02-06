package oOOO0O0O.oO0OOO0;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* renamed from: oOOO0O0O.oO0OOO0.OooOO0o  reason: case insensitive filesystem */
public final class C7792OooOO0o implements Runnable {
    public final SequentialDisposable o0000OO;
    public final Runnable o0000OO0;
    public final long o0000OOO;
    public long o0000OOo;
    public long o0000Oo;
    public long o0000Oo0;
    public final /* synthetic */ C7794OooOOO0 o0000OoO;

    public C7792OooOO0o(C7794OooOOO0 oooOOO0, long j, C7791OooOO0O oooOO0O, long j2, SequentialDisposable sequentialDisposable, long j3) {
        this.o0000OoO = oooOOO0;
        this.o0000OO0 = oooOO0O;
        this.o0000OO = sequentialDisposable;
        this.o0000OOO = j3;
        this.o0000Oo0 = j2;
        this.o0000Oo = j;
    }

    public final void run() {
        long j;
        this.o0000OO0.run();
        SequentialDisposable sequentialDisposable = this.o0000OO;
        if (!sequentialDisposable.isDisposed()) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            C7794OooOOO0 oooOOO0 = this.o0000OoO;
            oooOOO0.getClass();
            long HISPj7KHQ7 = C7793OooOOO.HISPj7KHQ7(timeUnit);
            long j2 = C7793OooOOO.o0000OO;
            long j3 = this.o0000Oo0;
            int i = ((HISPj7KHQ7 + j2) > j3 ? 1 : ((HISPj7KHQ7 + j2) == j3 ? 0 : -1));
            long j4 = this.o0000OOO;
            if (i < 0 || HISPj7KHQ7 >= j3 + j4 + j2) {
                j = HISPj7KHQ7 + j4;
                long j5 = this.o0000OOo + 1;
                this.o0000OOo = j5;
                this.o0000Oo = j - (j4 * j5);
            } else {
                long j6 = this.o0000Oo;
                long j7 = this.o0000OOo + 1;
                this.o0000OOo = j7;
                j = (j7 * j4) + j6;
            }
            this.o0000Oo0 = HISPj7KHQ7;
            sequentialDisposable.replace(oooOOO0.Wja3o2vx62(this, j - HISPj7KHQ7, timeUnit));
        }
    }
}
