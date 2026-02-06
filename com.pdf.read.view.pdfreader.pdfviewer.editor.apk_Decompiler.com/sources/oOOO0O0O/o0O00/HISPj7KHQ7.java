package oOOO0O0O.o0O00;

import java.util.concurrent.ThreadFactory;

public final class HISPj7KHQ7 implements ThreadFactory {
    public final synchronized Thread newThread(Runnable runnable) {
        Thread thread;
        thread = new Thread(runnable, "glide-disk-lru-cache-thread");
        thread.setPriority(1);
        return thread;
    }
}
