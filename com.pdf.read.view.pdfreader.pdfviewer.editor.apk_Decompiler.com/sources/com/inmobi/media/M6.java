package com.inmobi.media;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class M6 {
    public static final ScheduledExecutorService a;

    /* renamed from: b  reason: collision with root package name */
    public static final ExecutorService f4384b = Executors.newSingleThreadExecutor(new C5960p5("LogSingle", true));
    public static final Semaphore c = new Semaphore(1);
    public static final AtomicBoolean d = new AtomicBoolean(false);

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(5, new C5960p5("Log", true));
        C8255OooO0o0.OooOO0o(newScheduledThreadPool, "newScheduledThreadPool(...)");
        a = newScheduledThreadPool;
    }
}
