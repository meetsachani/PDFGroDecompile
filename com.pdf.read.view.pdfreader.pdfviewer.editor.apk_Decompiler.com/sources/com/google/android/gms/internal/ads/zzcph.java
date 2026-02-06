package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;

public final class zzcph implements zzhgr {
    private final zzhha zza;

    private zzcph(zzcoz zzcoz, zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzcph zza(zzcoz zzcoz, zzhha zzhha) {
        return new zzcph(zzcoz, zzhha);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfyv zzo = ((Boolean) zzbd.zzc().zzb(zzbde.zzmY)).booleanValue() ? zzfyv.zzo(new zzddv(((zzcql) this.zza).zzb(), zzcaf.zza)) : zzfyv.zzn();
        zzhgz.zzb(zzo);
        return zzo;
    }
}
