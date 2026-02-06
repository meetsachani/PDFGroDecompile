package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import oOOO0O0O.OoooOo0.C0772OooO00o;

final class zzic extends C0772OooO00o {
    final /* synthetic */ zzif zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzic(zzif zzif, int i) {
        super(20);
        this.zza = zzif;
    }

    public final /* bridge */ /* synthetic */ Object create(Object obj) {
        String str = (String) obj;
        Preconditions.checkNotEmpty(str);
        zzif zzif = this.zza;
        return zzif.zzu.zzf().zzx((String) null, zzgi.zzbn) ? zzif.zze(zzif, str) : zzif.zzd(zzif, str);
    }
}
