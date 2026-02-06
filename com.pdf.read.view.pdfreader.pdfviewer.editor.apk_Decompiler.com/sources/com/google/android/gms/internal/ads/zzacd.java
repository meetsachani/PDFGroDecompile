package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzacd implements Runnable {
    public final /* synthetic */ zzaci zza;
    public final /* synthetic */ Exception zzb;

    public /* synthetic */ zzacd(zzaci zzaci, Exception exc) {
        this.zza = zzaci;
        this.zzb = exc;
    }

    public final void run() {
        zzaci.zza(this.zza, this.zzb);
    }
}
