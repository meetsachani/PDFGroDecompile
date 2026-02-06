package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

public final class zzepp implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzepp(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha2;
        this.zzb = zzhha4;
    }

    public static zzepp zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzepp(zzhha, zzhha2, zzhha3, zzhha4);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeou(zzesb.zzc(), ((Long) zzbet.zzf.zze()).longValue(), (Clock) this.zza.zzb(), zzffu.zzc(), (zzdsj) this.zzb.zzb());
    }
}
