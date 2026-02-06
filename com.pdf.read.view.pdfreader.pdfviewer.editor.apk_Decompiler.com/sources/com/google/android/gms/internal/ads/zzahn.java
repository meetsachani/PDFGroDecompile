package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Locale;
import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class zzahn {
    public final long zza;
    public final long zzb;
    public final int zzc;

    public zzahn(long j, long j2, int i) {
        zzdd.zzd(j < j2);
        this.zza = j;
        this.zzb = j2;
        this.zzc = i;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahn.class == obj.getClass()) {
            zzahn zzahn = (zzahn) obj;
            return this.zza == zzahn.zza && this.zzb == zzahn.zzb && this.zzc == zzahn.zzc;
        }
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.zza), Long.valueOf(this.zzb), Integer.valueOf(this.zzc)});
    }

    public final String toString() {
        long j = this.zza;
        long j2 = this.zzb;
        int i = this.zzc;
        String str = zzex.zza;
        Locale locale = Locale.US;
        StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Segment: startTimeMs=", ", endTimeMs=", j);
        OooOO0o.append(j2);
        OooOO0o.append(", speedDivisor=");
        OooOO0o.append(i);
        return OooOO0o.toString();
    }
}
