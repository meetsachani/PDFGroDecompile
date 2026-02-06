package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzchl;
import com.google.android.gms.internal.ads.zzdso;
import com.google.android.gms.internal.ads.zzffu;
import com.google.android.gms.internal.ads.zzhgr;
import com.google.android.gms.internal.ads.zzhha;

public final class zzr implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzr(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzr zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzr(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzo(((zzchl) this.zza).zza(), (zzdso) this.zzb.zzb(), zzffu.zzc());
    }
}
