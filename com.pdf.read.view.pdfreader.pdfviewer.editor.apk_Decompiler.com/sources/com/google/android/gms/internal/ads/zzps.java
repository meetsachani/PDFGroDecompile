package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzps {
    public static final zzps zza = new zzpq().zzd();
    public final boolean zzb;
    public final boolean zzc;
    public final boolean zzd;

    public /* synthetic */ zzps(zzpq zzpq, zzpr zzpr) {
        this.zzb = zzpq.zza;
        this.zzc = zzpq.zzb;
        this.zzd = zzpq.zzc;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzps.class == obj.getClass()) {
            zzps zzps = (zzps) obj;
            return this.zzb == zzps.zzb && this.zzc == zzps.zzc && this.zzd == zzps.zzd;
        }
    }

    public final int hashCode() {
        boolean z = this.zzb;
        boolean z2 = this.zzc;
        return (z2 ? 1 : 0) + z2 + ((z ? 1 : 0) << true) + (this.zzd ? 1 : 0);
    }
}
