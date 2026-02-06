package com.google.android.gms.internal.ads;

import java.util.List;

public final class zzepu implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzepu(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzepu zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzepu(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzeuc zza2 = ((zzely) this.zza).zzb();
        zzeuc zzeuc = (zzeou) this.zzb.zzb();
        if (true == ((List) this.zzc.zzb()).contains("2")) {
            zza2 = zzeuc;
        }
        zzhgz.zzb(zza2);
        return zza2;
    }
}
