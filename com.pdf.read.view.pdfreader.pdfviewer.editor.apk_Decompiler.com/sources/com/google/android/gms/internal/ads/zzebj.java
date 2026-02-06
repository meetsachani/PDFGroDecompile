package com.google.android.gms.internal.ads;

public final class zzebj implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzebj(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzebj zzc(zzhha zzhha, zzhha zzhha2) {
        return new zzebj(zzhha, zzhha2);
    }

    /* renamed from: zza */
    public final zzebi zzb() {
        return new zzebi((zzeaw) this.zza.zzb(), ((zzebb) this.zzb).zzb());
    }
}
