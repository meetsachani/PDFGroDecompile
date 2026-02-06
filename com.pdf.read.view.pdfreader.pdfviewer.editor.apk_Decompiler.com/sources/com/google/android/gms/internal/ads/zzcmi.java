package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzcmi implements Runnable {
    public final /* synthetic */ zzcmq zza;
    public final /* synthetic */ Throwable zzb;

    public /* synthetic */ zzcmi(zzcmq zzcmq, Throwable th) {
        this.zza = zzcmq;
        this.zzb = th;
    }

    public final void run() {
        zzcmq.zzh(this.zza, this.zzb);
    }
}
