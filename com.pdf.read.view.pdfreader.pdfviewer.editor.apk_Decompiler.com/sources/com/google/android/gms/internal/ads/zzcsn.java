package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

public final class zzcsn implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzcsn(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzcsn zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzcsn(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return ((zzcic) this.zzb).zzb().zzc((Clock) this.zza.zzb(), ((zzcvp) this.zzc).zzc().zzf);
    }
}
