package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class zzav {
    private final zzau[] zza;

    public zzav(long j, zzau... zzauArr) {
        this.zza = zzauArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zzav.class == obj.getClass() && Arrays.equals(this.zza, ((zzav) obj).zza);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.zza) * 31) + ((int) -9223372034707292159L);
    }

    public final String toString() {
        return OooOOO0.OooO00o("entries=", Arrays.toString(this.zza), "");
    }

    public final int zza() {
        return this.zza.length;
    }

    public final zzau zzb(int i) {
        return this.zza[i];
    }

    public final zzav zzc(zzau... zzauArr) {
        int length = zzauArr.length;
        if (length == 0) {
            return this;
        }
        zzau[] zzauArr2 = this.zza;
        String str = zzex.zza;
        int length2 = zzauArr2.length;
        Object[] copyOf = Arrays.copyOf(zzauArr2, length2 + length);
        System.arraycopy(zzauArr, 0, copyOf, length2, length);
        return new zzav(C.TIME_UNSET, (zzau[]) copyOf);
    }

    public final zzav zzd(@Nullable zzav zzav) {
        return zzav == null ? this : zzc(zzav.zza);
    }

    public zzav(List list) {
        this.zza = (zzau[]) list.toArray(new zzau[0]);
    }
}
