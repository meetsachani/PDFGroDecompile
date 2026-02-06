package oOOO0O0O.oO0Ooo0;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7793OooOOO;

/* renamed from: oOOO0O0O.oO0Ooo0.OooO0o  reason: case insensitive filesystem */
public final class C7995OooO0o implements Runnable {
    private final long execTime;
    private final Runnable run;
    private final C7998OooO0oo worker;

    public C7995OooO0o(Runnable runnable, C7998OooO0oo oooO0oo, long j) {
        this.run = runnable;
        this.worker = oooO0oo;
        this.execTime = j;
    }

    public final void run() {
        if (!this.worker.o0000OOO) {
            C7998OooO0oo oooO0oo = this.worker;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            oooO0oo.getClass();
            long HISPj7KHQ7 = C7793OooOOO.HISPj7KHQ7(timeUnit);
            long j = this.execTime;
            if (j > HISPj7KHQ7) {
                try {
                    Thread.sleep(j - HISPj7KHQ7);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    DxDJysLV5r.OooOOo(e);
                    return;
                }
            }
            if (!this.worker.o0000OOO) {
                this.run.run();
            }
        }
    }
}
