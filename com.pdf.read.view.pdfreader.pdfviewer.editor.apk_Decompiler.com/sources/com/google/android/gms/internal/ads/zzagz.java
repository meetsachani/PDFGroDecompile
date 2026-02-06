package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame;
import java.util.Arrays;
import java.util.Objects;

public final class zzagz extends zzahf {
    public final String zza;
    public final boolean zzb;
    public final boolean zzc;
    public final String[] zzd;
    private final zzahf[] zze;

    public zzagz(String str, boolean z, boolean z2, String[] strArr, zzahf[] zzahfArr) {
        super(ChapterTocFrame.ID);
        this.zza = str;
        this.zzb = z;
        this.zzc = z2;
        this.zzd = strArr;
        this.zze = zzahfArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzagz.class == obj.getClass()) {
            zzagz zzagz = (zzagz) obj;
            return this.zzb == zzagz.zzb && this.zzc == zzagz.zzc && Objects.equals(this.zza, zzagz.zza) && Arrays.equals(this.zzd, zzagz.zzd) && Arrays.equals(this.zze, zzagz.zze);
        }
    }

    public final int hashCode() {
        return this.zza.hashCode() + (((((this.zzb ? 1 : 0) + true) * 31) + (this.zzc ? 1 : 0)) * 31);
    }
}
