package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;

public final class zzesi implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzesi(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
        this.zzc = zzhha4;
    }

    public static zzesi zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzesi(zzhha, zzhha2, zzhha3, zzhha4);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzesg(zzffu.zzc(), ((zzcvp) this.zza).zzc(), (PackageInfo) this.zzb.zzb(), ((zzchi) this.zzc).zzb());
    }
}
