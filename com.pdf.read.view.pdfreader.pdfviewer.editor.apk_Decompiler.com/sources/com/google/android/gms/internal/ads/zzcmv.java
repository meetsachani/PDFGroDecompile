package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzcmv implements Runnable {
    public final /* synthetic */ zzcnc zza;

    public /* synthetic */ zzcmv(zzcnc zzcnc) {
        this.zza = zzcnc;
    }

    public final void run() {
        this.zza.zzb.execute(new zzcmx(this.zza));
    }
}
