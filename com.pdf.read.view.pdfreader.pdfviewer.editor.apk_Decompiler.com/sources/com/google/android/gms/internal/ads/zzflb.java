package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzflb implements Runnable {
    final /* synthetic */ zzfld zza;

    public zzflb(zzfld zzfld) {
        Objects.requireNonNull(zzfld);
        this.zza = zzfld;
    }

    public final void run() {
        this.zza.zzI();
    }
}
