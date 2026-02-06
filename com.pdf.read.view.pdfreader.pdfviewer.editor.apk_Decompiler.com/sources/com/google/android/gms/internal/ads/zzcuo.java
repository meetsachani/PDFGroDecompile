package com.google.android.gms.internal.ads;

import android.content.Context;

public final class zzcuo implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzcuo(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzcuo zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzcuo(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcun((Context) this.zza.zzb(), ((zzchz) this.zzb).zza(), ((zzcvp) this.zzc).zzc());
    }
}
