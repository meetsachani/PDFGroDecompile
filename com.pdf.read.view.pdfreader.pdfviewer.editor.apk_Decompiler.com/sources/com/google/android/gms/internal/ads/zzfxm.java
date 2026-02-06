package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.o00oO0o.C3038OoooO;

final class zzfxm extends zzgab implements Serializable {
    final zzfve zza;
    final zzgab zzb;

    public zzfxm(zzfve zzfve, zzgab zzgab) {
        this.zza = zzfve;
        this.zzb = zzgab;
    }

    public final int compare(Object obj, Object obj2) {
        zzfve zzfve = this.zza;
        return this.zzb.compare(zzfve.apply(obj), zzfve.apply(obj2));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfxm) {
            zzfxm zzfxm = (zzfxm) obj;
            return this.zza.equals(zzfxm.zza) && this.zzb.equals(zzfxm.zzb);
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        return C3038OoooO.OooO0o(this.zzb.toString(), ".onResultOf(", this.zza.toString(), ")");
    }
}
