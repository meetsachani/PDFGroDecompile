package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzcge implements Runnable {
    final /* synthetic */ zzcgf zza;

    public zzcge(zzcgf zzcgf) {
        Objects.requireNonNull(zzcgf);
        this.zza = zzcgf;
    }

    public final void run() {
        zzcge.super.destroy();
    }
}
