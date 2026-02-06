package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzcbn implements Runnable {
    final /* synthetic */ zzcbp zza;

    public zzcbn(zzcbp zzcbp) {
        Objects.requireNonNull(zzcbp);
        this.zza = zzcbp;
    }

    public final void run() {
        this.zza.zzK("surfaceDestroyed", new String[0]);
    }
}
