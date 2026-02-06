package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

public final class zzemf implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzemf(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzemf zza(zzhha zzhha, zzhha zzhha2) {
        return new zzemf(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzemd((Clock) this.zza.zzb(), ((zzcvp) this.zzb).zzc());
    }
}
