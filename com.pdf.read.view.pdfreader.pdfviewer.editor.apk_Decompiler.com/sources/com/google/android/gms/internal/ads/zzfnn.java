package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzfnn implements Runnable {
    final /* synthetic */ zzfns zza;

    public zzfnn(zzfns zzfns) {
        Objects.requireNonNull(zzfns);
        this.zza = zzfns;
    }

    public final void run() {
        this.zza.zzl.zzb();
    }
}
