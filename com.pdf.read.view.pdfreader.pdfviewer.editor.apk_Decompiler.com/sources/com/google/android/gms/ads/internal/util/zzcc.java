package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzchl;
import com.google.android.gms.internal.ads.zzhgr;
import com.google.android.gms.internal.ads.zzhha;

public final class zzcc implements zzhgr {
    private final zzhha zza;

    private zzcc(zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzcc zza(zzhha zzhha) {
        return new zzcc(zzhha);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcb(((zzchl) this.zza).zza());
    }
}
