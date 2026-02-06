package com.google.android.gms.internal.ads;

import java.util.Objects;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzgne extends zzgfm {
    private final zzgoy zza;

    public zzgne(zzgoy zzgoy) {
        this.zza = zzgoy;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgne)) {
            return false;
        }
        zzgoy zzgoy = ((zzgne) obj).zza;
        zzgoy zzgoy2 = this.zza;
        return zzgoy2.zzc().zzg().equals(zzgoy.zzc().zzg()) && zzgoy2.zzc().zzi().equals(zzgoy.zzc().zzi()) && zzgoy2.zzc().zzh().equals(zzgoy.zzc().zzh());
    }

    public final int hashCode() {
        zzgoy zzgoy = this.zza;
        return Objects.hash(new Object[]{zzgoy.zzc(), zzgoy.zzd()});
    }

    public final String toString() {
        zzgoy zzgoy = this.zza;
        String zzi = zzgoy.zzc().zzi();
        int ordinal = zzgoy.zzc().zzg().ordinal();
        return C2371HISPj7KHQ7.OooO00o("(typeUrl=", zzi, ", outputPrefixType=", ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK", ")");
    }

    public final boolean zza() {
        return this.zza.zzc().zzg() != zzgvf.RAW;
    }

    public final zzgoy zzb() {
        return this.zza;
    }
}
