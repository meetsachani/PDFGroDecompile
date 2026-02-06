package com.google.android.gms.internal.ads;

import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;

final class zzgpe {
    private final Class zza;
    private final Class zzb;

    public /* synthetic */ zzgpe(Class cls, Class cls2, zzgpf zzgpf) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgpe)) {
            return false;
        }
        zzgpe zzgpe = (zzgpe) obj;
        return zzgpe.zza.equals(this.zza) && zzgpe.zzb.equals(this.zzb);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        return C0810OooO0o.OooO0oo(this.zza.getSimpleName(), " with serialization type: ", this.zzb.getSimpleName());
    }
}
