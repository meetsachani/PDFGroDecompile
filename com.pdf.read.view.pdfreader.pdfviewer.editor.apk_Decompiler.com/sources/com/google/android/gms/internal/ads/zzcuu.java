package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicLong;

public final class zzcuu {
    private final AtomicLong zza;

    public zzcuu(zzfcn zzfcn) {
        AtomicLong atomicLong = new AtomicLong();
        this.zza = atomicLong;
        atomicLong.set(zzfcn.zza.zza.zzt.get());
    }

    public final long zza() {
        return this.zza.get();
    }

    public final void zzb(long j) {
        this.zza.set(j);
    }
}
