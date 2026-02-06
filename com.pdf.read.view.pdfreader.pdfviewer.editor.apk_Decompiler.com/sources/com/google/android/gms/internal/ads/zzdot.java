package com.google.android.gms.internal.ads;

public final class zzdot implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzdot(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzdot zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzdot(zzhha, zzhha2, zzhha3);
    }

    public final /* synthetic */ Object zzb() {
        int i = ((zzcvp) this.zzc).zzc().zzo.zza;
        if (i != 0) {
            return i + -1 != 0 ? ((zzeiu) this.zzb).zzb() : ((zzeiu) this.zza).zzb();
        }
        throw null;
    }
}
