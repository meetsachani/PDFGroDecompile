package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzcbm implements Runnable {
    final /* synthetic */ zzcbp zza;

    public zzcbm(zzcbp zzcbp) {
        Objects.requireNonNull(zzcbp);
        this.zza = zzcbp;
    }

    public final void run() {
        this.zza.zzK("surfaceCreated", new String[0]);
    }
}
