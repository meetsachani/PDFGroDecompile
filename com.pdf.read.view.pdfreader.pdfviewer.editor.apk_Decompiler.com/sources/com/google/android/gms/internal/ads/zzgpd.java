package com.google.android.gms.internal.ads;

import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;

final class zzgpd {
    private final Class zza;
    private final zzgxe zzb;

    public /* synthetic */ zzgpd(Class cls, zzgxe zzgxe, zzgpf zzgpf) {
        this.zza = cls;
        this.zzb = zzgxe;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgpd)) {
            return false;
        }
        zzgpd zzgpd = (zzgpd) obj;
        return zzgpd.zza.equals(this.zza) && zzgpd.zzb.equals(this.zzb);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        return C0810OooO0o.OooO0oo(this.zza.getSimpleName(), ", object identifier: ", String.valueOf(this.zzb));
    }
}
