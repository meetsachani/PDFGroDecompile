package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ironsource.d9;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class zzaes {
    public final zzaev zza;
    public final zzaev zzb;

    public zzaes(zzaev zzaev, zzaev zzaev2) {
        this.zza = zzaev;
        this.zzb = zzaev2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaes.class == obj.getClass()) {
            zzaes zzaes = (zzaes) obj;
            return this.zza.equals(zzaes.zza) && this.zzb.equals(zzaes.zzb);
        }
    }

    public final int hashCode() {
        return this.zzb.hashCode() + (this.zza.hashCode() * 31);
    }

    public final String toString() {
        zzaev zzaev = this.zza;
        zzaev zzaev2 = this.zzb;
        return OooOOO0.OooO0O0(d9.i.d, zzaev.toString(), zzaev.equals(zzaev2) ? "" : ", ".concat(zzaev2.toString()), d9.i.e);
    }
}
