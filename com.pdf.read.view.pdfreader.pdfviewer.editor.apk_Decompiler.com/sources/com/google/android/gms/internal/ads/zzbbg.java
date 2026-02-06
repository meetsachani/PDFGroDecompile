package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzbbg implements Runnable {
    final /* synthetic */ zzbbk zza;

    public zzbbg(zzbbk zzbbk) {
        Objects.requireNonNull(zzbbk);
        this.zza = zzbbk;
    }

    public final void run() {
        zzbbk.zzh(this.zza);
    }
}
