package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzfkx implements Runnable {
    final /* synthetic */ zzfld zza;

    public zzfkx(zzfld zzfld) {
        Objects.requireNonNull(zzfld);
        this.zza = zzfld;
    }

    public final void run() {
        this.zza.zzw();
    }
}
