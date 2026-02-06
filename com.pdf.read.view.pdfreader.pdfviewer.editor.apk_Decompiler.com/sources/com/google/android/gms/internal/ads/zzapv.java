package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.ironsource.d9;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzapv {
    private final String zza;
    private final String zzb;

    public zzapv(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzapv.class == obj.getClass()) {
            zzapv zzapv = (zzapv) obj;
            return TextUtils.equals(this.zza, zzapv.zza) && TextUtils.equals(this.zzb, zzapv.zzb);
        }
    }

    public final int hashCode() {
        return this.zzb.hashCode() + (this.zza.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Header[name=");
        sb.append(this.zza);
        sb.append(",value=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.zzb, d9.i.e);
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
