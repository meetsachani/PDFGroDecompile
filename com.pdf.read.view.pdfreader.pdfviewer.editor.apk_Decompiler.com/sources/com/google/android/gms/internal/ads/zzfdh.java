package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzv;
import java.util.Objects;

final class zzfdh implements zzgdj {
    final /* synthetic */ zzfdi zza;
    final /* synthetic */ int zzb;

    public zzfdh(zzfdi zzfdi, int i) {
        this.zzb = i;
        Objects.requireNonNull(zzfdi);
        this.zza = zzfdi;
    }

    public final void zza(Throwable th) {
        zzv.zzp().zzw(th, "BufferingUrlPinger.attributionReportingManager");
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zza.zzb((String) obj, this.zzb, (zzcyi) null);
    }
}
