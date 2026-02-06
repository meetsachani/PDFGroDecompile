package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class zzcd {
    public static final zzcd zza = new zzcd(0, 0, 1.0f);
    public final int zzb;
    public final int zzc;
    public final float zzd;

    static {
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
    }

    public zzcd(int i, int i2, float f) {
        this.zzb = i;
        this.zzc = i2;
        this.zzd = f;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzcd) {
            zzcd zzcd = (zzcd) obj;
            return this.zzb == zzcd.zzb && this.zzc == zzcd.zzc && this.zzd == zzcd.zzd;
        }
    }

    public final int hashCode() {
        int i = this.zzb + Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE;
        return Float.floatToRawIntBits(this.zzd) + (((i * 31) + this.zzc) * 31);
    }
}
