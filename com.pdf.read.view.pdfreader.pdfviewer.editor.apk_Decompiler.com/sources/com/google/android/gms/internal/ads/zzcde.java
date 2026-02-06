package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzv;
import java.util.Objects;

final class zzcde implements Runnable {
    final /* synthetic */ zzcdf zza;

    public zzcde(zzcdf zzcdf) {
        Objects.requireNonNull(zzcdf);
        this.zza = zzcdf;
    }

    public final void run() {
        zzv.zzA().zzc(this.zza);
    }
}
