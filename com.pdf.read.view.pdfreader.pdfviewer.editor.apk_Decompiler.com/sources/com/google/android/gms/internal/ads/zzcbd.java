package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzcbd implements Runnable {
    final /* synthetic */ zzcbf zza;

    public zzcbd(zzcbf zzcbf) {
        Objects.requireNonNull(zzcbf);
        this.zza = zzcbf;
    }

    public final void run() {
        zzcbf zzcbf = this.zza;
        if (zzcbf.zzr != null) {
            if (!zzcbf.zzs) {
                zzcbf.zzr.zzg();
                zzcbf.zzs = true;
            }
            zzcbf.zzr.zze();
        }
    }
}
