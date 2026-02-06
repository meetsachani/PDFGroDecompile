package com.google.ads.mediation.line;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LineSdkFactory$newThreadFactory$1 implements ThreadFactory {
    final /* synthetic */ String $poolName;
    private final AtomicInteger threadId = new AtomicInteger(1);

    public LineSdkFactory$newThreadFactory$1(String str) {
        this.$poolName = str;
    }

    public Thread newThread(Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        String str = this.$poolName;
        int andIncrement = this.threadId.getAndIncrement();
        return new Thread(runnable, "GMA-Mediation(" + str + ") " + andIncrement);
    }
}
