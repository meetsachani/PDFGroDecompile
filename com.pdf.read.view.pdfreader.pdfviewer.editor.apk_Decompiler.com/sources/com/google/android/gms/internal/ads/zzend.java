package com.google.android.gms.internal.ads;

public final class zzend implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzend(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
        this.zzc = zzhha4;
    }

    public static zzend zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzend(zzhha, zzhha2, zzhha3, zzhha4);
    }

    /* renamed from: zza */
    public final zzemy zzb() {
        return new zzemy(zzffu.zzc(), (zzdpz) this.zza.zzb(), (zzdun) this.zzb.zzb(), (zzena) this.zzc.zzb());
    }
}
