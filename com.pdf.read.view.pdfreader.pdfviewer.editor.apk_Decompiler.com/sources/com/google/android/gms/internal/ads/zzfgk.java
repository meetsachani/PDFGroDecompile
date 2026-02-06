package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.concurrent.Callable;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzfgk {
    public static final zzfgq zza(Callable callable, Object obj, zzfgs zzfgs) {
        return zzb(callable, zzfgs.zzb, obj, zzfgs);
    }

    public static final zzfgq zzb(Callable callable, zzgdy zzgdy, Object obj, zzfgs zzfgs) {
        return new zzfgq(zzfgs, obj, (String) null, zzfgs.zza, Collections.emptyList(), zzgdy.zzb(callable), (zzfgr) null);
    }

    public static final zzfgq zzc(C5537OooOoOO oooOoOO, Object obj, zzfgs zzfgs) {
        return new zzfgq(zzfgs, obj, (String) null, zzfgs.zza, Collections.emptyList(), oooOoOO, (zzfgr) null);
    }

    public static final zzfgq zzd(zzfgf zzfgf, zzgdy zzgdy, Object obj, zzfgs zzfgs) {
        return zzb(new zzfgj(zzfgf), zzgdy, obj, zzfgs);
    }
}
