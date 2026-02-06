package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;

public final class zzvb extends zzbl {
    private final zzap zzb;

    public zzvb(zzap zzap) {
        this.zzb = zzap;
    }

    public final int zza(Object obj) {
        return obj == zzva.zzc ? 0 : -1;
    }

    public final int zzb() {
        return 1;
    }

    public final int zzc() {
        return 1;
    }

    public final zzbj zzd(int i, zzbj zzbj, boolean z) {
        Object obj = null;
        Integer num = z ? 0 : null;
        if (z) {
            obj = zzva.zzc;
        }
        zzbj.zzi(num, obj, 0, C.TIME_UNSET, 0, zzb.zza, true);
        return zzbj;
    }

    public final zzbk zze(int i, zzbk zzbk, long j) {
        zzbk zzbk2 = zzbk;
        zzbk.zza(zzbk.zza, this.zzb, (Object) null, C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, false, true, (zzaj) null, 0, C.TIME_UNSET, 0, 0, 0);
        zzbk zzbk3 = zzbk;
        zzbk3.zzk = true;
        return zzbk3;
    }

    public final Object zzf(int i) {
        return zzva.zzc;
    }
}
