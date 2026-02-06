package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzqb implements Runnable {
    public final /* synthetic */ zzqg zza;
    public final /* synthetic */ Exception zzb;

    public /* synthetic */ zzqb(zzqg zzqg, Exception exc) {
        this.zza = zzqg;
        this.zzb = exc;
    }

    public final void run() {
        zzqg.zzf(this.zza, this.zzb);
    }
}
