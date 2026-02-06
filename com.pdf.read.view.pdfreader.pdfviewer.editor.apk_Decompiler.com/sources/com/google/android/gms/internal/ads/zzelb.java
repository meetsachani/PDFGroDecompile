package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzdt;
import com.google.android.gms.ads.internal.client.zzt;
import java.util.concurrent.atomic.AtomicReference;

public final class zzelb implements zzcyk {
    private final AtomicReference zza = new AtomicReference();

    public final void zza(zzdt zzdt) {
        this.zza.set(zzdt);
    }

    public final void zzh(zzt zzt) {
        zzezf.zza(this.zza, new zzela(zzt));
    }
}
