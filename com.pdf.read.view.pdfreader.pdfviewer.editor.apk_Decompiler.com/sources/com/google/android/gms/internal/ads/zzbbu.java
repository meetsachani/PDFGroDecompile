package com.google.android.gms.internal.ads;

import java.util.concurrent.Future;

public final /* synthetic */ class zzbbu implements Runnable {
    public final /* synthetic */ zzcak zza;
    public final /* synthetic */ Future zzb;

    public /* synthetic */ zzbbu(zzcak zzcak, Future future) {
        this.zza = zzcak;
        this.zzb = future;
    }

    public final void run() {
        if (this.zza.isCancelled()) {
            this.zzb.cancel(true);
        }
    }
}
