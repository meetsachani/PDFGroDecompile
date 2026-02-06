package com.google.android.gms.internal.ads;

public final class zzdft implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzdft(zzdff zzdff, zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzdft zzc(zzdff zzdff, zzhha zzhha, zzhha zzhha2) {
        return new zzdft(zzdff, zzhha, zzhha2);
    }

    /* renamed from: zza */
    public final zzbyk zzb() {
        return new zzbyk(((zzchl) this.zza).zza(), ((zzcvp) this.zzb).zzc().zzf);
    }
}
