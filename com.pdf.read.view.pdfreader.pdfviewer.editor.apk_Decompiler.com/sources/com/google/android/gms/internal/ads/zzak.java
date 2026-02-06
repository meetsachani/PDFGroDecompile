package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class zzak {
    public final Uri zza;
    @Nullable
    public final String zzb = null;
    @Nullable
    public final zzah zzc = null;
    @Nullable
    public final zzac zzd = null;
    public final List zze;
    @Nullable
    public final String zzf;
    public final zzfyq zzg;
    @Nullable
    public final Object zzh;
    public final long zzi;

    static {
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
    }

    public /* synthetic */ zzak(Uri uri, String str, zzah zzah, zzac zzac, List list, String str2, zzfyq zzfyq, Object obj, long j, zzao zzao) {
        this.zza = uri;
        int i = zzay.zza;
        this.zze = list;
        this.zzf = null;
        this.zzg = zzfyq;
        int i2 = zzfyq.zzd;
        zzfyn zzfyn = new zzfyn();
        if (zzfyq.size() <= 0) {
            zzfyn.zzi();
            this.zzh = null;
            this.zzi = C.TIME_UNSET;
            return;
        }
        zzan zzan = (zzan) zzfyq.get(0);
        throw null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzak)) {
            return false;
        }
        zzak zzak = (zzak) obj;
        return this.zza.equals(zzak.zza) && this.zze.equals(zzak.zze) && this.zzg.equals(zzak.zzg);
    }

    public final int hashCode() {
        return (int) ((((long) ((this.zzg.hashCode() + C0810OooO0o.BsUTWEAMAI(this.zza.hashCode() * 923521, 961, this.zze)) * 31)) * 31) + C.TIME_UNSET);
    }
}
