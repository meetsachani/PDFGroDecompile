package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzdh implements Runnable {
    public final /* synthetic */ zzdi zza;
    public final /* synthetic */ Object zzb;

    public /* synthetic */ zzdh(zzdi zzdi, Object obj) {
        this.zza = zzdi;
        this.zzb = obj;
    }

    public final void run() {
        zzdi.zzb(this.zza, this.zzb);
    }
}
