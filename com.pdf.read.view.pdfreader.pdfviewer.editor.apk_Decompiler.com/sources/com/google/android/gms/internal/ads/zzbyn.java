package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class zzbyn implements ThreadFactory {
    private final AtomicInteger zza = new AtomicInteger(1);

    public zzbyn(zzbyo zzbyo) {
        Objects.requireNonNull(zzbyo);
    }

    public final Thread newThread(@NonNull Runnable runnable) {
        return new Thread(runnable, C2371HISPj7KHQ7.cWbN6pumKk(this.zza.getAndIncrement(), "AdWorker(SCION_TASK_EXECUTOR) #"));
    }
}
