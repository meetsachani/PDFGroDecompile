package com.google.android.gms.internal.ads;

import java.util.Objects;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzghb extends zzgga {
    private final int zza;
    private final int zzb;
    private final int zzc = 16;
    private final zzggz zzd;

    public /* synthetic */ zzghb(int i, int i2, int i3, zzggz zzggz, zzgha zzgha) {
        this.zza = i;
        this.zzb = i2;
        this.zzd = zzggz;
    }

    public static zzggy zzd() {
        return new zzggy((zzgha) null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzghb)) {
            return false;
        }
        zzghb zzghb = (zzghb) obj;
        return zzghb.zza == this.zza && zzghb.zzb == this.zzb && zzghb.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzghb.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), 16, this.zzd});
    }

    public final String toString() {
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("AesEax Parameters (variant: ", String.valueOf(this.zzd), ", ");
        OooOOO0.append(this.zzb);
        OooOOO0.append("-byte IV, 16-byte tag, and ");
        return C2371HISPj7KHQ7.OooO0o0(OooOOO0, this.zza, "-byte key)");
    }

    public final boolean zza() {
        return this.zzd != zzggz.zzc;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzggz zze() {
        return this.zzd;
    }
}
