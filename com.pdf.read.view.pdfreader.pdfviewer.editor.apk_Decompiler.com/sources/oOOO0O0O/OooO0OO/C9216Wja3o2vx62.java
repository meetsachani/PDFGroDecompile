package oOOO0O0O.oOOO0OO;

import java.util.logging.Level;

/* renamed from: oOOO0O0O.oOOO0OO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9216Wja3o2vx62 implements Runnable, C9209OooO0Oo {
    private final C9203BsUTWEAMAI eventBus;
    private volatile boolean executorRunning;
    private final C9208OooO0OO queue = new Object();

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oOOO0OO.OooO0OO, java.lang.Object] */
    public C9216Wja3o2vx62(C9203BsUTWEAMAI bsUTWEAMAI) {
        this.eventBus = bsUTWEAMAI;
    }

    public final void HISPj7KHQ7(OooOO0 oooOO0, Object obj) {
        C9207OooO0O0 HISPj7KHQ7 = C9207OooO0O0.HISPj7KHQ7(oooOO0, obj);
        synchronized (this) {
            try {
                this.queue.HISPj7KHQ7(HISPj7KHQ7);
                if (!this.executorRunning) {
                    this.executorRunning = true;
                    this.eventBus.eyd3OXAZgV().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void run() {
        while (true) {
            try {
                C9207OooO0O0 eyd3OXAZgV = this.queue.eyd3OXAZgV();
                if (eyd3OXAZgV == null) {
                    synchronized (this) {
                        eyd3OXAZgV = this.queue.Wja3o2vx62();
                        if (eyd3OXAZgV == null) {
                            this.executorRunning = false;
                            this.executorRunning = false;
                            return;
                        }
                    }
                }
                C9203BsUTWEAMAI bsUTWEAMAI = this.eventBus;
                bsUTWEAMAI.getClass();
                Object obj = eyd3OXAZgV.HISPj7KHQ7;
                OooOO0 oooOO0 = eyd3OXAZgV.Wja3o2vx62;
                C9207OooO0O0.Wja3o2vx62(eyd3OXAZgV);
                if (oooOO0.eyd3OXAZgV) {
                    bsUTWEAMAI.BsUTWEAMAI(oooOO0, obj);
                }
            } catch (InterruptedException e) {
                try {
                    C9215SJowARcXwM DxDJysLV5r = this.eventBus.DxDJysLV5r();
                    Level level = Level.WARNING;
                    DxDJysLV5r.cWbN6pumKk(level, Thread.currentThread().getName() + " was interruppted", e);
                    this.executorRunning = false;
                    return;
                } catch (Throwable th) {
                    this.executorRunning = false;
                    throw th;
                }
            }
        }
    }
}
