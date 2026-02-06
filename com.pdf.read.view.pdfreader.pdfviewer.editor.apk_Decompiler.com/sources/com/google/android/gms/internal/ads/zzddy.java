package com.google.android.gms.internal.ads;

import android.content.Context;

public final class zzddy implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzddy(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzddy zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzddy(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzddx((Context) this.zza.zzb(), ((zzhhd) this.zzb).zzb(), ((zzcrr) this.zzc).zzc());
    }
}
