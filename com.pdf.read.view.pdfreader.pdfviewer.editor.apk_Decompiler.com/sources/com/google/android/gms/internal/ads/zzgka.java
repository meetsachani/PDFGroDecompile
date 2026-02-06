package com.google.android.gms.internal.ads;

import java.util.Objects;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class zzgka extends zzgga {
    private final zzgjz zza;

    private zzgka(zzgjz zzgjz) {
        this.zza = zzgjz;
    }

    public static zzgka zzc(zzgjz zzgjz) {
        return new zzgka(zzgjz);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzgka) && ((zzgka) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzgka.class, this.zza});
    }

    public final String toString() {
        return OooOOO0.OooO00o("XChaCha20Poly1305 Parameters (variant: ", this.zza.toString(), ")");
    }

    public final boolean zza() {
        return this.zza != zzgjz.zzc;
    }

    public final zzgjz zzb() {
        return this.zza;
    }
}
