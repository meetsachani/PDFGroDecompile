package com.google.android.gms.internal.ads;

public final class zzebb implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzebb(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzebb zzc(zzhha zzhha, zzhha zzhha2) {
        return new zzebb(zzhha, zzhha2);
    }

    /* renamed from: zza */
    public final zzeba zzb() {
        return new zzeba(((zzeat) this.zza).zzb(), ((zzchi) this.zzb).zzb());
    }
}
