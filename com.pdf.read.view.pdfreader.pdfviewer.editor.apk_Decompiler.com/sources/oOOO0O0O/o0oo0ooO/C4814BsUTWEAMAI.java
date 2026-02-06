package oOOO0O0O.o0oO0Ooo;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: oOOO0O0O.o0oO0Ooo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4814BsUTWEAMAI implements ThreadFactory {
    private final ThreadFactory delegate;
    private final String name;
    public final boolean o0000OO;
    public final C4817R7N8DF4OVS o0000OO0;
    private final AtomicInteger threadNum = new AtomicInteger();

    public C4814BsUTWEAMAI(ThreadFactory threadFactory, String str, C4817R7N8DF4OVS r7n8df4ovs, boolean z) {
        this.delegate = threadFactory;
        this.name = str;
        this.o0000OO0 = r7n8df4ovs;
        this.o0000OO = z;
    }

    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.delegate.newThread(new C4815DxDJysLV5r(0, this, runnable));
        newThread.setName("glide-" + this.name + "-thread-" + this.threadNum.getAndIncrement());
        return newThread;
    }
}
