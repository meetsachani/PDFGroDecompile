package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.zzu;

public final class zzckk implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzckk(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzckk zza(zzhha zzhha, zzhha zzhha2) {
        return new zzckk(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzu(((zzchl) this.zza).zza(), (String) this.zzb.zzb());
    }
}
