package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzeyd implements Runnable {
    public final /* synthetic */ zzeyg zza;

    public /* synthetic */ zzeyd(zzeyg zzeyg) {
        this.zza = zzeyg;
    }

    public final void run() {
        this.zza.zzb.zzA().execute(new zzeyc(this.zza));
    }
}
