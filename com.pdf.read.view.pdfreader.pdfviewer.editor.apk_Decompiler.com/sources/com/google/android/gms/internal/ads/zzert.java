package com.google.android.gms.internal.ads;

import android.content.Intent;

public final class zzert implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzert(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzert zzc(zzhha zzhha, zzhha zzhha2) {
        return new zzert(zzhha, zzhha2);
    }

    /* renamed from: zza */
    public final zzerr zzb() {
        return new zzerr(((zzchl) this.zza).zza(), (Intent) this.zzb.zzb());
    }
}
