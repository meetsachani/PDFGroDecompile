package com.google.android.gms.internal.ads;

import com.ironsource.ch;
import java.util.Objects;

final class zzcbo implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzcbp zzb;

    public zzcbo(zzcbp zzcbp, boolean z) {
        this.zza = z;
        Objects.requireNonNull(zzcbp);
        this.zzb = zzcbp;
    }

    public final void run() {
        this.zzb.zzK("windowVisibilityChanged", ch.k, String.valueOf(this.zza));
    }
}
