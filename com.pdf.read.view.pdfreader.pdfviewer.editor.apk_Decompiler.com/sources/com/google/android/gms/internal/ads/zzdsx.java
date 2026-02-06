package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

public final class zzdsx implements zzhgr {
    private final zzhha zza;

    private zzdsx(zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzdsx zza(zzhha zzhha) {
        return new zzdsx(zzhha);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdsw((Clock) this.zza.zzb());
    }
}
