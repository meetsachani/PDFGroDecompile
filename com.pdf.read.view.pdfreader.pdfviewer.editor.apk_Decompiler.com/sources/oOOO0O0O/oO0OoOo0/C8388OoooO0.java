package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.DxDJysLV5r;
import kotlinx.coroutines.cWbN6pumKk;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oo00O.C8581eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.OoooO0  reason: case insensitive filesystem */
public final class C8388OoooO0 extends cWbN6pumKk implements C8371OooOoOO {
    @NotNull
    private final Executor executor;

    public C8388OoooO0(Executor executor2) {
        this.executor = executor2;
        C8581eyd3OXAZgV.HISPj7KHQ7(executor2);
    }

    public final C8378Oooo000 DxDJysLV5r(long j, Runnable runnable, C9869SJowARcXwM sJowARcXwM) {
        Executor executor2 = this.executor;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor2 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor2 : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7("The task was rejected", e);
                C8395OoooOoO ooooOoO = (C8395OoooOoO) sJowARcXwM.get(C8362OooOOo0.o0000OO);
                if (ooooOoO != null) {
                    ooooOoO.Wja3o2vx62(HISPj7KHQ7);
                }
            }
        }
        return scheduledFuture != null ? new C8375OooOooo(scheduledFuture) : DxDJysLV5r.o0000OOO.DxDJysLV5r(j, runnable, sJowARcXwM);
    }

    public final Executor OooO0O0() {
        return this.executor;
    }

    public final void close() {
        Executor executor2 = this.executor;
        ExecutorService executorService = executor2 instanceof ExecutorService ? (ExecutorService) executor2 : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final void dispatch(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        try {
            this.executor.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7("The task was rejected", e);
            C8395OoooOoO ooooOoO = (C8395OoooOoO) sJowARcXwM.get(C8362OooOOo0.o0000OO);
            if (ooooOoO != null) {
                ooooOoO.Wja3o2vx62(HISPj7KHQ7);
            }
            C8374OooOooO.Wja3o2vx62().dispatch(sJowARcXwM, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8388OoooO0) && ((C8388OoooO0) obj).executor == this.executor;
    }

    public final void eyd3OXAZgV(long j, C8347OooO0O0 oooO0O0) {
        Executor executor2 = this.executor;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor2 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor2 : null;
        if (scheduledExecutorService != null) {
            C8416o0ooOO0 o0oooo0 = new C8416o0ooOO0(this, oooO0O0);
            C9869SJowARcXwM context = oooO0O0.getContext();
            try {
                scheduledFuture = scheduledExecutorService.schedule(o0oooo0, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7("The task was rejected", e);
                C8395OoooOoO ooooOoO = (C8395OoooOoO) context.get(C8362OooOOo0.o0000OO);
                if (ooooOoO != null) {
                    ooooOoO.Wja3o2vx62(HISPj7KHQ7);
                }
            }
        }
        if (scheduledFuture != null) {
            oooO0O0.cWbN6pumKk(new C8408SJowARcXwM(scheduledFuture));
        } else {
            DxDJysLV5r.o0000OOO.eyd3OXAZgV(j, oooO0O0);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.executor);
    }

    public final String toString() {
        return this.executor.toString();
    }
}
