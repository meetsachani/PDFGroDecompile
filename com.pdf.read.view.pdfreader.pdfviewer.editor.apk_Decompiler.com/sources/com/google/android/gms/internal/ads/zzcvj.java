package com.google.android.gms.internal.ads;

import android.content.Context;

public final class zzcvj implements zzhgr {
    private final zzcvh zza;
    private final zzhha zzb;

    private zzcvj(zzcvh zzcvh, zzhha zzhha) {
        this.zza = zzcvh;
        this.zzb = zzhha;
    }

    public static zzcvj zza(zzcvh zzcvh, zzhha zzhha) {
        return new zzcvj(zzcvh, zzhha);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Context zzb2 = this.zza.zzb(((zzchl) this.zzb).zza());
        zzhgz.zzb(zzb2);
        return zzb2;
    }
}
