package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;

public final class zzehk {
    @Nullable
    private zzehb zza;

    public zzehk() {
    }

    public static zzehk zzb(zzehb zzehb) {
        return new zzehk(zzehb);
    }

    public final zzehb zza(Clock clock, zzehd zzehd, zzedr zzedr, zzfjy zzfjy) {
        zzehb zzehb = this.zza;
        return zzehb != null ? zzehb : new zzehb(clock, zzehd, zzedr, zzfjy);
    }

    private zzehk(zzehb zzehb) {
        this.zza = zzehb;
    }
}
