package com.google.android.gms.internal.ads;

import java.util.Objects;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzghx extends zzgga {
    private final int zza;
    private final zzghv zzb;

    public /* synthetic */ zzghx(int i, zzghv zzghv, zzghw zzghw) {
        this.zza = i;
        this.zzb = zzghv;
    }

    public static zzghu zzc() {
        return new zzghu((zzghw) null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzghx)) {
            return false;
        }
        zzghx zzghx = (zzghx) obj;
        return zzghx.zza == this.zza && zzghx.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzghx.class, Integer.valueOf(this.zza), this.zzb});
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0o0(C2371HISPj7KHQ7.OooOOO0("AesGcmSiv Parameters (variant: ", String.valueOf(this.zzb), ", "), this.zza, "-byte key)");
    }

    public final boolean zza() {
        return this.zzb != zzghv.zzc;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzghv zzd() {
        return this.zzb;
    }
}
