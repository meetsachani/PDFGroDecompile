package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;

public final class zzie {
    public final String zza;
    public final zzz zzb;
    public final zzz zzc;
    public final int zzd;
    public final int zze;

    public zzie(String str, zzz zzz, zzz zzz2, int i, int i2) {
        boolean z = true;
        if (i != 0) {
            if (i2 == 0) {
                i2 = 0;
            } else {
                z = false;
            }
        }
        zzdd.zzd(z);
        zzdd.zzc(str);
        this.zza = str;
        this.zzb = zzz;
        zzz2.getClass();
        this.zzc = zzz2;
        this.zzd = i;
        this.zze = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzie.class == obj.getClass()) {
            zzie zzie = (zzie) obj;
            return this.zzd == zzie.zzd && this.zze == zzie.zze && this.zza.equals(zzie.zza) && this.zzb.equals(zzie.zzb) && this.zzc.equals(zzie.zzc);
        }
    }

    public final int hashCode() {
        int i = this.zzd + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        int hashCode = this.zza.hashCode() + (((i * 31) + this.zze) * 31);
        int hashCode2 = this.zzb.hashCode() + (hashCode * 31);
        return this.zzc.hashCode() + (hashCode2 * 31);
    }
}
