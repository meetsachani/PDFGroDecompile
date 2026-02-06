package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzfgi {
    final /* synthetic */ zzfgs zza;
    private final Object zzb;
    private final List zzc;

    public /* synthetic */ zzfgi(zzfgs zzfgs, Object obj, List list, zzfgr zzfgr) {
        Objects.requireNonNull(zzfgs);
        this.zza = zzfgs;
        this.zzb = obj;
        this.zzc = list;
    }

    public final zzfgq zza(Callable callable) {
        List list = this.zzc;
        zzgdl zzb2 = zzgdn.zzb(list);
        C5537OooOoOO zza2 = zzb2.zza(new zzfgh(), zzcaf.zzg);
        zzfgs zzfgs = this.zza;
        return new zzfgq(zzfgs, this.zzb, (String) null, zza2, list, zzb2.zza(callable, zzfgs.zzb), (zzfgr) null);
    }
}
