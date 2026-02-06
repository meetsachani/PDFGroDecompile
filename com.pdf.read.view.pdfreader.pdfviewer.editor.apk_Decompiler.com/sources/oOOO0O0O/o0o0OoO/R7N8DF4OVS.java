package oOOO0O0O.o0O0ooO;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class R7N8DF4OVS implements ThreadFactory {
    private final AtomicInteger mCount = new AtomicInteger(1);

    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "ModernAsyncTask #" + this.mCount.getAndIncrement());
    }
}
