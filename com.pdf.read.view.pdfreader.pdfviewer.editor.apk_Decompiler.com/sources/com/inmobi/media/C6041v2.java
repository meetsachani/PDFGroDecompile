package com.inmobi.media;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.v2  reason: case insensitive filesystem */
public abstract class C6041v2 {
    public static final W9 a = new W9(TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new C5960p5("ClickManagerExecutor", true));

    static {
        int i = W9.a;
    }

    public static void a(Runnable runnable, V9 v9) {
        try {
            W9 w9 = a;
            w9.getClass();
            C8255OooO0o0.OooOO0(v9);
            w9.execute(new A2(runnable, v9));
        } catch (RejectedExecutionException unused) {
        }
    }
}
