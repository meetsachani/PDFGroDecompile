package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzavr;
import com.google.android.gms.internal.ads.zzavt;
import com.google.android.gms.internal.ads.zzavu;
import java.util.Objects;
import java.util.concurrent.Callable;

final class zzq implements Callable {
    final /* synthetic */ zzu zza;

    public zzq(zzu zzu) {
        Objects.requireNonNull(zzu);
        this.zza = zzu;
    }

    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzu zzu = this.zza;
        return new zzavu(zzavt.zzt(zzu.zzd, new zzavr(zzu.zza.afmaVersion, false)));
    }
}
