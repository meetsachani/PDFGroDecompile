package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ironsource.d9;
import java.util.Objects;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzcl {
    public static final zzcl zza = new zzcl(-1, -1, -1);
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;

    public zzcl(int i, int i2, int i3) {
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = zzex.zzK(i3) ? zzex.zzk(i3) * i2 : -1;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcl)) {
            return false;
        }
        zzcl zzcl = (zzcl) obj;
        return this.zzb == zzcl.zzb && this.zzc == zzcl.zzc && this.zzd == zzcl.zzd;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioFormat[sampleRate=");
        sb.append(this.zzb);
        sb.append(", channelCount=");
        sb.append(this.zzc);
        sb.append(", encoding=");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.zzd, d9.i.e);
    }
}
