package com.google.android.gms.internal.ads;

public final class zzclf implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzclf(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzclf zzc(zzhha zzhha, zzhha zzhha2) {
        return new zzclf(zzhha, zzhha2);
    }

    /* renamed from: zza */
    public final zzcle zzb() {
        return new zzcle(((zzhgv) this.zza).zzb(), ((zzhgv) this.zzb).zzb());
    }
}
