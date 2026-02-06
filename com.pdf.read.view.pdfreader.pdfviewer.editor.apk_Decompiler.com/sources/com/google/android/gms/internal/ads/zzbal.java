package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzbal {
    final long zza;
    final String zzb;
    final int zzc;

    public zzbal(long j, String str, int i) {
        this.zza = j;
        this.zzb = str;
        this.zzc = i;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof zzbal)) {
            return false;
        }
        zzbal zzbal = (zzbal) obj;
        return zzbal.zza == this.zza && zzbal.zzc == this.zzc;
    }

    public final int hashCode() {
        return (int) this.zza;
    }
}
