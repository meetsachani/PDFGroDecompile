package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ironsource.d9;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzaev {
    public static final zzaev zza = new zzaev(0, 0);
    public final long zzb;
    public final long zzc;

    public zzaev(long j, long j2) {
        this.zzb = j;
        this.zzc = j2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaev.class == obj.getClass()) {
            zzaev zzaev = (zzaev) obj;
            return this.zzb == zzaev.zzb && this.zzc == zzaev.zzc;
        }
    }

    public final int hashCode() {
        return (((int) this.zzb) * 31) + ((int) this.zzc);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[timeUs=");
        sb.append(this.zzb);
        sb.append(", position=");
        return C2371HISPj7KHQ7.OooO0o(sb, this.zzc, d9.i.e);
    }
}
