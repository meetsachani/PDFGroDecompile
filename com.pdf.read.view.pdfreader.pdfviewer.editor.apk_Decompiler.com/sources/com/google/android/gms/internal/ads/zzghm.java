package com.google.android.gms.internal.ads;

import java.util.Objects;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzghm extends zzgga {
    private final int zza;
    private final int zzb = 12;
    private final int zzc = 16;
    private final zzghk zzd;

    public /* synthetic */ zzghm(int i, int i2, int i3, zzghk zzghk, zzghl zzghl) {
        this.zza = i;
        this.zzd = zzghk;
    }

    public static zzghj zzc() {
        return new zzghj((zzghl) null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzghm)) {
            return false;
        }
        zzghm zzghm = (zzghm) obj;
        return zzghm.zza == this.zza && zzghm.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzghm.class, Integer.valueOf(this.zza), 12, 16, this.zzd});
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0o0(C2371HISPj7KHQ7.OooOOO0("AesGcm Parameters (variant: ", String.valueOf(this.zzd), ", 12-byte IV, 16-byte tag, and "), this.zza, "-byte key)");
    }

    public final boolean zza() {
        return this.zzd != zzghk.zzc;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzghk zzd() {
        return this.zzd;
    }
}
