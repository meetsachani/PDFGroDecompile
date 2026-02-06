package com.bytedance.sdk.component.Da.Eq;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class EM implements ThreadFactory {
    public static volatile boolean Eq;
    private final AtomicInteger EM = new AtomicInteger(1);
    protected final ThreadGroup Is;
    protected final String vDE;

    public EM(String str) {
        this.Is = new ThreadGroup("pag_g_".concat(String.valueOf(str)));
        this.vDE = Is(str);
    }

    public Thread Is(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    public Thread newThread(Runnable runnable) {
        if (Eq) {
            return null;
        }
        ThreadGroup threadGroup = this.Is;
        Thread Is2 = Is(threadGroup, runnable, this.vDE + "_" + this.EM.getAndIncrement());
        if (Is2.isDaemon()) {
            Is2.setDaemon(false);
        }
        return Is2;
    }

    public static String Is(String str) {
        return "pag_".concat(String.valueOf(str));
    }
}
