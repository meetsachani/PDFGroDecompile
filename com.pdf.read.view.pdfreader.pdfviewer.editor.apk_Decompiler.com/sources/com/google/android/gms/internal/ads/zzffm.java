package com.google.android.gms.internal.ads;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzffm implements ThreadFactory {
    private final AtomicInteger zza = new AtomicInteger(1);

    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, C2371HISPj7KHQ7.cWbN6pumKk(this.zza.getAndIncrement(), "AdWorker(NG) #"));
    }
}
