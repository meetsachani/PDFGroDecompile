package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzchl;
import com.google.android.gms.internal.ads.zzchz;
import com.google.android.gms.internal.ads.zzcko;
import com.google.android.gms.internal.ads.zzepn;
import com.google.android.gms.internal.ads.zzhgr;
import com.google.android.gms.internal.ads.zzhha;

public final class zzg implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzg(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha;
        this.zzb = zzhha4;
    }

    public static zzg zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzg(zzhha, zzhha2, zzhha3, zzhha4);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzf(((zzchl) this.zza).zza(), zzcko.zza(), zzepn.zzc(), ((zzchz) this.zzb).zza());
    }
}
