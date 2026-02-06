package com.inmobi.media;

import java.util.concurrent.Callable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class W9 extends ThreadPoolExecutor {
    public static final /* synthetic */ int a = 0;

    public W9(TimeUnit timeUnit, PriorityBlockingQueue priorityBlockingQueue, C5960p5 p5Var) {
        super(1, 1, 0, timeUnit, priorityBlockingQueue, p5Var);
    }

    public final RunnableFuture newTaskFor(Callable callable) {
        C8255OooO0o0.OooOOO0(callable, "callable");
        return (RunnableFuture) callable;
    }

    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        return (RunnableFuture) runnable;
    }
}
