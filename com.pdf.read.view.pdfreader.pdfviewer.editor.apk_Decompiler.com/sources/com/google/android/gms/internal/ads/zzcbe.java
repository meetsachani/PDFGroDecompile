package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzcbe implements Runnable {
    final /* synthetic */ zzcbf zza;

    public zzcbe(zzcbf zzcbf) {
        Objects.requireNonNull(zzcbf);
        this.zza = zzcbf;
    }

    public final void run() {
        zzcbf zzcbf = this.zza;
        if (zzcbf.zzr != null) {
            zzcbf.zzr.zzd();
        }
    }
}
