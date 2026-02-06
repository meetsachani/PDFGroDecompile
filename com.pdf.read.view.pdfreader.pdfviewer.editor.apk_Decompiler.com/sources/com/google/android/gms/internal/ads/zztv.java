package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

final class zztv {
    public final String zza;
    public final boolean zzb;
    public final boolean zzc;

    public zztv(String str, boolean z, boolean z2) {
        this.zza = str;
        this.zzb = z;
        this.zzc = z2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == zztv.class) {
            zztv zztv = (zztv) obj;
            return TextUtils.equals(this.zza, zztv.zza) && this.zzb == zztv.zzb && this.zzc == zztv.zzc;
        }
    }

    public final int hashCode() {
        int i = 1231;
        int hashCode = (((this.zza.hashCode() + 31) * 31) + (true != this.zzb ? 1237 : 1231)) * 31;
        if (true != this.zzc) {
            i = 1237;
        }
        return hashCode + i;
    }
}
