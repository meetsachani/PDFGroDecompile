package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

public final class zzfkd implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;
    private final zzhha zzd;

    private zzfkd(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
        this.zzd = zzhha4;
    }

    public static zzfkd zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzfkd(zzhha, zzhha2, zzhha3, zzhha4);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfkc((zzfle) this.zza.zzb(), ((zzfkm) this.zzb).zzb(), ((zzchl) this.zzc).zza(), (Clock) this.zzd.zzb());
    }
}
