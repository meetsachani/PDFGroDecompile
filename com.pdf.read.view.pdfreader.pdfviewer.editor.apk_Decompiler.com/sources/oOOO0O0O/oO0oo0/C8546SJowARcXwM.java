package oOOO0O0O.oO0oo0;

import java.util.concurrent.Executor;
import kotlinx.coroutines.cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo0.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C8546SJowARcXwM extends cWbN6pumKk {
    private final int corePoolSize;
    @NotNull
    private C8549eyd3OXAZgV coroutineScheduler;
    private final long idleWorkerKeepAliveNs;
    private final int maxPoolSize;
    @NotNull
    private final String schedulerName;

    public C8546SJowARcXwM(int i, int i2, String str, long j) {
        this.corePoolSize = i;
        this.maxPoolSize = i2;
        this.idleWorkerKeepAliveNs = j;
        this.schedulerName = str;
        this.coroutineScheduler = new C8549eyd3OXAZgV(i, i2, str, j);
    }

    public final Executor OooO0O0() {
        return this.coroutineScheduler;
    }

    public final void OooOoOO(Runnable runnable, C8539OooO00o oooO00o, boolean z) {
        this.coroutineScheduler.DxDJysLV5r(runnable, oooO00o, z);
    }

    public final void dispatch(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        C8549eyd3OXAZgV.OyIbF7L6XB(this.coroutineScheduler, runnable, false, 6);
    }

    public final void dispatchYield(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        C8549eyd3OXAZgV.OyIbF7L6XB(this.coroutineScheduler, runnable, true, 2);
    }
}
