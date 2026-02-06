package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzchl;
import com.google.android.gms.internal.ads.zzhgr;
import com.google.android.gms.internal.ads.zzhha;

public final class zze implements zzhgr {
    private final zzhha zza;

    private zze(zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zze zza(zzhha zzhha) {
        return new zze(zzhha);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzd(((zzchl) this.zza).zza());
    }
}
