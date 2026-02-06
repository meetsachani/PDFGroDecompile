package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

final class zzgcy extends zzgcz {
    final /* synthetic */ zzgda zza;
    private final Callable zzc;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzgcy(zzgda zzgda, Callable callable, Executor executor) {
        super(zzgda, executor);
        Objects.requireNonNull(zzgda);
        this.zza = zzgda;
        this.zzc = callable;
    }

    public final Object zza() throws Exception {
        return this.zzc.call();
    }

    public final String zzb() {
        return this.zzc.toString();
    }

    public final void zzc(Object obj) {
        this.zza.zzc(obj);
    }
}
