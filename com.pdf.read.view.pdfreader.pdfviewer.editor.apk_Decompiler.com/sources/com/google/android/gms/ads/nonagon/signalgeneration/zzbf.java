package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzddv;
import com.google.android.gms.internal.ads.zzdep;
import com.google.android.gms.internal.ads.zzffu;
import com.google.android.gms.internal.ads.zzgdy;
import com.google.android.gms.internal.ads.zzhgr;
import com.google.android.gms.internal.ads.zzhha;

public final class zzbf implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzbf(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha4;
    }

    public static zzbf zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzbf(zzhha, zzhha2, zzhha3, zzhha4);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdep zzdep = (zzw) this.zza.zzb();
        zzdep zzdep2 = (zzbm) this.zzb.zzb();
        zzgdy zzc2 = zzffu.zzc();
        if (((Integer) this.zzc.zzb()).intValue() == 2) {
            zzdep = zzdep2;
        }
        return new zzddv(zzdep, zzc2);
    }
}
