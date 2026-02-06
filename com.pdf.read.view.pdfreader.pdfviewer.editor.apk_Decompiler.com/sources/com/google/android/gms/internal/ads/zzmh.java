package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

public final class zzmh {
    public static final zzmh zza = new zzmh(new zzmg());
    public final zzfyv zzb;
    @Nullable
    public final Double zzc = null;
    @Nullable
    public final Double zzd = null;
    public final boolean zze = true;
    public final boolean zzf = false;
    public final boolean zzg = true;
    public final boolean zzh = true;

    private zzmh(zzmg zzmg) {
        this.zzb = zzmg.zza;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof zzmh) && this.zzb.equals(((zzmh) obj).zzb);
    }

    public final int hashCode() {
        zzfyv zzfyv = this.zzb;
        Boolean bool = Boolean.TRUE;
        return Objects.hash(new Object[]{zzfyv, null, null, bool, Boolean.FALSE, bool, bool});
    }
}
