package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzvu extends zzyy {
    private final zzbm zza;

    public zzvu(zzyw zzyw, zzbm zzbm) {
        super(zzyw);
        this.zza = zzbm;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!super.equals(obj) || !(obj instanceof zzvu)) {
            return false;
        }
        return this.zza.equals(((zzvu) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode() + (super.hashCode() * 31);
    }

    public final zzz zza(int i) {
        return this.zza.zzb(zzd().zze(i));
    }

    public final zzz zzb() {
        return this.zza.zzb(zzd().zzf());
    }

    public final zzbm zzc() {
        return this.zza;
    }
}
