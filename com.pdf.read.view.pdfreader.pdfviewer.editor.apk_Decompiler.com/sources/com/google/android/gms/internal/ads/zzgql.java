package com.google.android.gms.internal.ads;

import java.util.Objects;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzgql extends zzgqo {
    private final int zza;
    private final int zzb;
    private final zzgqj zzc;
    private final zzgqi zzd;

    public /* synthetic */ zzgql(int i, int i2, zzgqj zzgqj, zzgqi zzgqi, zzgqk zzgqk) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = zzgqj;
        this.zzd = zzgqi;
    }

    public static zzgqh zze() {
        return new zzgqh((zzgqk) null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgql)) {
            return false;
        }
        zzgql zzgql = (zzgql) obj;
        return zzgql.zza == this.zza && zzgql.zzd() == zzd() && zzgql.zzc == this.zzc && zzgql.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzgql.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc, this.zzd});
    }

    public final String toString() {
        StringBuilder OooO0oo = OooOOO0.OooO0oo("HMAC Parameters (variant: ", String.valueOf(this.zzc), ", hashType: ", String.valueOf(this.zzd), ", ");
        OooO0oo.append(this.zzb);
        OooO0oo.append("-byte tags, and ");
        return C2371HISPj7KHQ7.OooO0o0(OooO0oo, this.zza, "-byte key)");
    }

    public final boolean zza() {
        return this.zzc != zzgqj.zzd;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        zzgqj zzgqj = this.zzc;
        if (zzgqj == zzgqj.zzd) {
            return this.zzb;
        }
        if (zzgqj == zzgqj.zza || zzgqj == zzgqj.zzb || zzgqj == zzgqj.zzc) {
            return this.zzb + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final zzgqi zzf() {
        return this.zzd;
    }

    public final zzgqj zzg() {
        return this.zzc;
    }
}
