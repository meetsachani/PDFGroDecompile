package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

public final class zzcvu implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzcvu(zzcvt zzcvt, zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzcvu zza(zzcvt zzcvt, zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzcvu(zzcvt, zzhha, zzhha2, zzhha3, zzhha4);
    }

    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzcvt.zza((Context) this.zza.zzb(), ((zzchz) this.zzb).zza(), ((zzcrr) this.zzc).zzc(), zzcjx.zzc());
    }
}
