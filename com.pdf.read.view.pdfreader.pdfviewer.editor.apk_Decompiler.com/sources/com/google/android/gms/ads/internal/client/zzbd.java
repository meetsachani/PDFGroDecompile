package com.google.android.gms.ads.internal.client;

import com.google.android.gms.internal.ads.zzbcw;
import com.google.android.gms.internal.ads.zzbcx;
import com.google.android.gms.internal.ads.zzbdc;

public final class zzbd {
    private static final zzbd zza = new zzbd();
    private final zzbcw zzb;
    private final zzbcx zzc;
    private final zzbdc zzd;

    public zzbd() {
        zzbcw zzbcw = new zzbcw();
        zzbcx zzbcx = new zzbcx();
        zzbdc zzbdc = new zzbdc();
        this.zzb = zzbcw;
        this.zzc = zzbcx;
        this.zzd = zzbdc;
    }

    public static zzbcw zza() {
        return zza.zzb;
    }

    public static zzbcx zzb() {
        return zza.zzc;
    }

    public static zzbdc zzc() {
        return zza.zzd;
    }
}
