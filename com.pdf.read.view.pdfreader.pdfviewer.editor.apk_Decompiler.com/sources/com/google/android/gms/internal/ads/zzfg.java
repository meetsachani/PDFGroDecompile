package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;

public final class zzfg implements zzau {
    public final float zza;
    public final float zzb;

    public zzfg(float f, float f2) {
        boolean z = false;
        if (f >= -90.0f && f <= 90.0f && f2 >= -180.0f && f2 <= 180.0f) {
            z = true;
        }
        zzdd.zze(z, "Invalid latitude or longitude");
        this.zza = f;
        this.zzb = f2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzfg.class == obj.getClass()) {
            zzfg zzfg = (zzfg) obj;
            return this.zza == zzfg.zza && this.zzb == zzfg.zzb;
        }
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.zza) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        return Float.floatToIntBits(this.zzb) + (floatToIntBits * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.zza + ", longitude=" + this.zzb;
    }

    public final /* synthetic */ void zza(zzar zzar) {
    }
}
