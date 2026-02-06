package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame;
import java.util.Arrays;
import java.util.Objects;

public final class zzagy extends zzahf {
    public final String zza;
    public final int zzb;
    public final int zzc;
    public final long zzd;
    public final long zze;
    private final zzahf[] zzg;

    public zzagy(String str, int i, int i2, long j, long j2, zzahf[] zzahfArr) {
        super(ChapterFrame.ID);
        this.zza = str;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = j;
        this.zze = j2;
        this.zzg = zzahfArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzagy.class == obj.getClass()) {
            zzagy zzagy = (zzagy) obj;
            return this.zzb == zzagy.zzb && this.zzc == zzagy.zzc && this.zzd == zzagy.zzd && this.zze == zzagy.zze && Objects.equals(this.zza, zzagy.zza) && Arrays.equals(this.zzg, zzagy.zzg);
        }
    }

    public final int hashCode() {
        int i = this.zzb + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        String str = this.zza;
        long j = this.zze;
        long j2 = this.zzd;
        return str.hashCode() + (((((((i * 31) + this.zzc) * 31) + ((int) j2)) * 31) + ((int) j)) * 31);
    }
}
