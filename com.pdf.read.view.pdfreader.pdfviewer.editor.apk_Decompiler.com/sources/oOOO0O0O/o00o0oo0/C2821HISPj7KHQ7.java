package oOOO0O0O.o00o0Oo0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o0Oo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2821HISPj7KHQ7 implements ThreadFactory {
    private final AtomicInteger mThreadCount = new AtomicInteger(0);
    public final /* synthetic */ boolean o0000OO0;

    public C2821HISPj7KHQ7(boolean z) {
        this.o0000OO0 = z;
    }

    public final Thread newThread(Runnable runnable) {
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(this.o0000OO0 ? "WM.task-" : "androidx.work-");
        OooOO0O.append(this.mThreadCount.incrementAndGet());
        return new Thread(runnable, OooOO0O.toString());
    }
}
