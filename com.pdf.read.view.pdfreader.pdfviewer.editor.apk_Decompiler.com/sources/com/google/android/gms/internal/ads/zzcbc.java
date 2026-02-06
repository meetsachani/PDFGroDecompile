package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzcbc implements Runnable {
    final /* synthetic */ zzcbf zza;

    public zzcbc(zzcbf zzcbf) {
        Objects.requireNonNull(zzcbf);
        this.zza = zzcbf;
    }

    public final void run() {
        zzcbf zzcbf = this.zza;
        if (zzcbf.zzr != null) {
            zzcbf.zzr.zzd();
            zzcbf.zzr.zzi();
        }
    }
}
