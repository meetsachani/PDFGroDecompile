package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzcri implements zzehc {
    public final List zza;

    public zzcri(List list) {
        this.zza = list;
    }

    public final void zzr() {
        for (C5537OooOoOO zzr : this.zza) {
            zzgdn.zzr(zzr, new zzcrh(this), zzgef.zzc());
        }
    }

    public zzcri(zzcra zzcra) {
        this.zza = Collections.singletonList(zzgdn.zzh(zzcra));
    }
}
