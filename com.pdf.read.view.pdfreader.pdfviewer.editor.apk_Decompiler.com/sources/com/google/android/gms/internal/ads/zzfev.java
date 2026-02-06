package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzfev implements zzfet {
    private final String zza;

    public zzfev(String str) {
        this.zza = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof zzfev)) {
            return false;
        }
        return this.zza.equals(((zzfev) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}
