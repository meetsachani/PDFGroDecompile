package com.google.android.gms.internal.ads;

import android.content.Context;

public final class zzerq implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzerq(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
        this.zzc = zzhha4;
    }

    public static zzerq zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzerq(zzhha, zzhha2, zzhha3, zzhha4);
    }

    /* renamed from: zza */
    public final zzero zzb() {
        return new zzero(zzffu.zzc(), ((zzcoq) this.zza).zza(), (Context) this.zzb.zzb(), ((zzhhd) this.zzc).zzb());
    }
}
