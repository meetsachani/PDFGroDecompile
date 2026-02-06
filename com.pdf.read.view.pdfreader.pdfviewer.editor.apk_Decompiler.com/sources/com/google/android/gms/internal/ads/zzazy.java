package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

final class zzazy implements Runnable {
    final /* synthetic */ View zza;
    final /* synthetic */ zzbac zzb;

    public zzazy(zzbac zzbac, View view) {
        this.zza = view;
        Objects.requireNonNull(zzbac);
        this.zzb = zzbac;
    }

    public final void run() {
        this.zzb.zzb(this.zza);
    }
}
