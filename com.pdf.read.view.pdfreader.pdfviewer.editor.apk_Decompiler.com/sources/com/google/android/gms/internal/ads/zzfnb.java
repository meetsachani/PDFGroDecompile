package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import java.util.Objects;

final class zzfnb implements Runnable {
    final /* synthetic */ zzfnc zza;
    private final WebView zzb;

    public zzfnb(zzfnc zzfnc) {
        Objects.requireNonNull(zzfnc);
        this.zza = zzfnc;
        this.zzb = zzfnc.zza;
    }

    public final void run() {
        this.zzb.destroy();
    }
}
