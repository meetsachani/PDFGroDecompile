package oOOO0O0O.o0O00OO;

import androidx.annotation.Nullable;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;

public final class DxDJysLV5r {
    public final HashMap HISPj7KHQ7 = new HashMap();
    @Nullable
    private volatile Wja3o2vx62 cb;
    private final boolean isActiveResourceRetentionAllowed;
    private volatile boolean isShutdown;
    private C3622OooOo0O listener;
    private final Executor monitorClearedResourcesExecutor;
    private final ReferenceQueue<C3623OooOo0o> resourceReferenceQueue = new ReferenceQueue<>();

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    public DxDJysLV5r(boolean z) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new Object());
        this.isActiveResourceRetentionAllowed = z;
        this.monitorClearedResourcesExecutor = newSingleThreadExecutor;
        newSingleThreadExecutor.execute(new C0404OooO0Oo((Object) this, 27));
    }

    public final void DxDJysLV5r(C3622OooOo0O oooOo0O) {
        synchronized (oooOo0O) {
            synchronized (this) {
                this.listener = oooOo0O;
            }
        }
    }

    public final synchronized void HISPj7KHQ7(C4724BsUTWEAMAI bsUTWEAMAI, C3623OooOo0o oooOo0o) {
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.HISPj7KHQ7.put(bsUTWEAMAI, new eyd3OXAZgV(bsUTWEAMAI, oooOo0o, this.resourceReferenceQueue, this.isActiveResourceRetentionAllowed));
        if (eyd3oxazgv != null) {
            eyd3oxazgv.eyd3OXAZgV = null;
            eyd3oxazgv.clear();
        }
    }

    public final void Wja3o2vx62() {
        while (!this.isShutdown) {
            try {
                eyd3OXAZgV((eyd3OXAZgV) this.resourceReferenceQueue.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final void eyd3OXAZgV(eyd3OXAZgV eyd3oxazgv) {
        synchronized (this) {
            this.HISPj7KHQ7.remove(eyd3oxazgv.HISPj7KHQ7);
            if (eyd3oxazgv.Wja3o2vx62) {
                C3627OooOoo oooOoo = eyd3oxazgv.eyd3OXAZgV;
                if (oooOoo != null) {
                    C3623OooOo0o oooOo0o = new C3623OooOo0o(oooOoo, true, false, eyd3oxazgv.HISPj7KHQ7, this.listener);
                    ((OooOOO) this.listener).R7N8DF4OVS(eyd3oxazgv.HISPj7KHQ7, oooOo0o);
                }
            }
        }
    }
}
