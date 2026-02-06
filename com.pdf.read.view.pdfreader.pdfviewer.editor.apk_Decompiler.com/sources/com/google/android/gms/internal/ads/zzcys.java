package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

final class zzcys implements Runnable {
    private final WeakReference zza;

    public /* synthetic */ zzcys(zzcyv zzcyv, zzcyu zzcyu) {
        this.zza = new WeakReference(zzcyv);
    }

    public final void run() {
        zzcyv zzcyv = (zzcyv) this.zza.get();
        if (zzcyv != null) {
            zzcyv.zzq(new zzcyq());
        }
    }
}
