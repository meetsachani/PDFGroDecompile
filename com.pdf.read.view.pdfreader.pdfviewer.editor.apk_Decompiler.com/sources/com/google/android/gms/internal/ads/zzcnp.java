package com.google.android.gms.internal.ads;

public final class zzcnp implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzcnp(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzcnp zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzcnp(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgdy zzc = zzffs.zzc();
        return new zzcni(((zzayz) this.zza.zzb()).zzc(), (zzbpf) this.zzb.zzb(), zzc);
    }
}
