package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzgdl {
    private final boolean zza;
    private final zzfyq zzb;

    public /* synthetic */ zzgdl(boolean z, zzfyq zzfyq, zzgdm zzgdm) {
        this.zza = z;
        this.zzb = zzfyq;
    }

    public final C5537OooOoOO zza(Callable callable, Executor executor) {
        return new zzgda(this.zzb, this.zza, executor, callable);
    }
}
