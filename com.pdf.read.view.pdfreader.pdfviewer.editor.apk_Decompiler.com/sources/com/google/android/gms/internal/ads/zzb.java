package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class zzb {
    public static final zzb zza = new zzb((Object) null, new zza[0], 0, C.TIME_UNSET, 0);
    private static final zza zze = new zza(0).zzb(0);
    public final int zzb = 0;
    public final long zzc = 0;
    public final int zzd;
    private final zza[] zzf;

    static {
        String str = zzex.zza;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    private zzb(@Nullable Object obj, zza[] zzaArr, long j, long j2, int i) {
        this.zzf = zzaArr;
        this.zzd = 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zzb.class == obj.getClass() && Arrays.equals(this.zzf, ((zzb) obj).zzf);
    }

    public final int hashCode() {
        int i = (int) C.TIME_UNSET;
        return Arrays.hashCode(this.zzf) + (i * 961);
    }

    public final String toString() {
        return C0810OooO0o.OooO0o("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[", "])");
    }

    public final zza zza(int i) {
        return i < 0 ? zze : this.zzf[i];
    }

    public final boolean zzb(int i) {
        zza(-1);
        return false;
    }
}
