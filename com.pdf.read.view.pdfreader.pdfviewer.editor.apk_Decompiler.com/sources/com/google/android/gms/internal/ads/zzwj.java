package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzwj {
    public final int zza;
    public final boolean zzb;

    public zzwj(int i, boolean z) {
        this.zza = i;
        this.zzb = z;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzwj.class == obj.getClass()) {
            zzwj zzwj = (zzwj) obj;
            return this.zza == zzwj.zza && this.zzb == zzwj.zzb;
        }
    }

    public final int hashCode() {
        return (this.zza * 31) + (this.zzb ? 1 : 0);
    }
}
