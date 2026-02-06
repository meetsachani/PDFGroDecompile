package com.bytedance.sdk.component.eV.EM.Is;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class Is implements ThreadFactory {
    private final ThreadGroup Is;
    private final AtomicInteger vDE = new AtomicInteger(1);

    public Is(String str) {
        this.Is = new ThreadGroup("tt_img_".concat(String.valueOf(str)));
    }

    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.Is;
        Thread thread = new Thread(threadGroup, runnable, "tt_img_" + this.vDE.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        return thread;
    }
}
