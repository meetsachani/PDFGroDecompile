package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zze;
import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

final class zzezb implements zzgdj {
    public zzezb(zzezd zzezd) {
        Objects.requireNonNull(zzezd);
    }

    public final void zza(Throwable th) {
        zze.zza("Notification of cache hit failed.");
    }

    public final /* synthetic */ void zzb(@NullableDecl Object obj) {
        Void voidR = (Void) obj;
        zze.zza("Notification of cache hit successful.");
    }
}
