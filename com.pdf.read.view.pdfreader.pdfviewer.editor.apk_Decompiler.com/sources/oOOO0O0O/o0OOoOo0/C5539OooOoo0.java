package oOOO0O0O.o0Ooooo0;

import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00o0Oo.C2817cWbN6pumKk;

/* renamed from: oOOO0O0O.o0Ooooo0.OooOoo0  reason: case insensitive filesystem */
public final class C5539OooOoo0 extends FutureTask implements C5537OooOoOO {
    private final C5528OooOOOo executionList = new Object();

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0Ooooo0.OooOOOo, java.lang.Object] */
    public C5539OooOoo0(C2817cWbN6pumKk cwbn6pumkk) {
        super(cwbn6pumkk);
    }

    public final void addListener(Runnable runnable, Executor executor) {
        this.executionList.HISPj7KHQ7(runnable, executor);
    }

    public final void done() {
        this.executionList.Wja3o2vx62();
    }

    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        return nanos <= 2147483647999999999L ? super.get(j, timeUnit) : super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
