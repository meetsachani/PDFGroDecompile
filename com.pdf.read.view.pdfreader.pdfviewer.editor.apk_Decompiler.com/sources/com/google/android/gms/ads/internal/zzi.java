package com.google.android.gms.ads.internal;

public final /* synthetic */ class zzi implements Runnable {
    public final /* synthetic */ zzk zza;
    public final /* synthetic */ boolean zzb;

    public /* synthetic */ zzi(zzk zzk, boolean z) {
        this.zza = zzk;
        this.zzb = z;
    }

    public final void run() {
        zzk.zzc(this.zza, this.zzb);
    }
}
