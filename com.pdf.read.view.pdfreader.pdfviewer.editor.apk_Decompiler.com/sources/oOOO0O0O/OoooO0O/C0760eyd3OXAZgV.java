package oOOO0O0O.OoooO0O;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: oOOO0O0O.OoooO0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C0760eyd3OXAZgV implements ThreadFactory {
    private static final String THREAD_NAME_STEM = "arch_disk_io_";
    private final AtomicInteger mThreadId = new AtomicInteger(0);

    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName(THREAD_NAME_STEM + this.mThreadId.getAndIncrement());
        return thread;
    }
}
