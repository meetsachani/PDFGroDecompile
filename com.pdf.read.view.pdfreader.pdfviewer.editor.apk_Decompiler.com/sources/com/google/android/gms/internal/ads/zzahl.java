package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Objects;

public final class zzahl extends zzahf {
    @Nullable
    public final String zza;
    public final String zzb;

    public zzahl(String str, @Nullable String str2, String str3) {
        super(str);
        this.zza = str2;
        this.zzb = str3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahl.class == obj.getClass()) {
            zzahl zzahl = (zzahl) obj;
            return this.zzf.equals(zzahl.zzf) && Objects.equals(this.zza, zzahl.zza) && Objects.equals(this.zzb, zzahl.zzb);
        }
    }

    public final int hashCode() {
        int hashCode = this.zzf.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        String str = this.zza;
        return this.zzb.hashCode() + (((hashCode * 31) + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return this.zzf + ": url=" + this.zzb;
    }
}
