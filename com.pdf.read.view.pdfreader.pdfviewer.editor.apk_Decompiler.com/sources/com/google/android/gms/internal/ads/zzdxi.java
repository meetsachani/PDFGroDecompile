package com.google.android.gms.internal.ads;

import android.content.Context;

public final class zzdxi implements zzhgr {
    private final zzhha zza;

    private zzdxi(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
    }

    public static zzdxi zza(zzhha zzhha, zzhha zzhha2) {
        return new zzdxi(zzhha, zzhha2);
    }

    /* renamed from: zzc */
    public final zzdye zzb() {
        return new zzdye((Context) this.zza.zzb(), zzffu.zzc());
    }
}
