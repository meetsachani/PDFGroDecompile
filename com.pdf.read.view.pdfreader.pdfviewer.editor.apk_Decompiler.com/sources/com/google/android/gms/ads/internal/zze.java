package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzdsj;

public final /* synthetic */ class zze implements Runnable {
    public final /* synthetic */ zzf zza;
    public final /* synthetic */ zzdsj zzb;
    public final /* synthetic */ Long zzc;

    public /* synthetic */ zze(zzf zzf, zzdsj zzdsj, Long l) {
        this.zza = zzf;
        this.zzb = zzdsj;
        this.zzc = l;
    }

    public final void run() {
        zzf.zzf(this.zzb, "cld_r", zzv.zzD().elapsedRealtime() - this.zzc.longValue());
    }
}
