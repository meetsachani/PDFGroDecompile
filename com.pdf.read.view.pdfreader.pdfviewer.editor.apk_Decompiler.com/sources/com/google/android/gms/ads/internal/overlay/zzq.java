package com.google.android.gms.ads.internal.overlay;

import com.google.android.gms.ads.internal.zzv;
import java.util.concurrent.Callable;

final class zzq implements Callable {
    private final long zza;

    public zzq(long j) {
        this.zza = j;
    }

    public final Object call() {
        if (AdOverlayInfoParcel.zzz.remove(Long.valueOf(this.zza)) == null) {
            return null;
        }
        zzv.zzp().zzw(new Exception("Key was non-null in AdOverlayObjectsCleanupTask"), "AdOverlayObjectsCleanupTask");
        return null;
    }
}
