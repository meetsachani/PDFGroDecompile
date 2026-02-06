package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzmi {
    public static final zzmi zza;
    public static final zzmi zzb;
    public final long zzc;
    public final long zzd;

    static {
        zzmi zzmi = new zzmi(0, 0);
        zza = zzmi;
        new zzmi(Long.MAX_VALUE, Long.MAX_VALUE);
        new zzmi(Long.MAX_VALUE, 0);
        new zzmi(0, Long.MAX_VALUE);
        zzb = zzmi;
    }

    public zzmi(long j, long j2) {
        boolean z = false;
        zzdd.zzd(j >= 0);
        zzdd.zzd(j2 >= 0 ? true : z);
        this.zzc = j;
        this.zzd = j2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzmi.class == obj.getClass()) {
            zzmi zzmi = (zzmi) obj;
            return this.zzc == zzmi.zzc && this.zzd == zzmi.zzd;
        }
    }

    public final int hashCode() {
        return (((int) this.zzc) * 31) + ((int) this.zzd);
    }
}
