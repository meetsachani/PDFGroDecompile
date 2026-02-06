package com.google.android.gms.internal.ads;

import java.util.List;

public final class zzeqp implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzeqp(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzeqp zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzeqp(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzeuc zza2 = ((zzesr) this.zza).zzb();
        zzeuc zzeuc = (zzeou) this.zzb.zzb();
        if (true == ((List) this.zzc.zzb()).contains("29")) {
            zza2 = zzeuc;
        }
        zzhgz.zzb(zza2);
        return zza2;
    }
}
