package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

final class zzmy implements Runnable {
    final /* synthetic */ zzr zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzqb zzc;
    final /* synthetic */ zzny zzd;

    public zzmy(zzny zzny, zzr zzr, boolean z, zzqb zzqb) {
        this.zza = zzr;
        this.zzb = z;
        this.zzc = zzqb;
        this.zzd = zzny;
    }

    public final void run() {
        zzny zzny = this.zzd;
        zzgl zzi = zzny.zzb;
        if (zzi == null) {
            C5436HISPj7KHQ7.OooO0o(zzny.zzu, "Discarding data. Failed to set user property");
            return;
        }
        zzr zzr = this.zza;
        Preconditions.checkNotNull(zzr);
        zzny.zzP(zzi, this.zzb ? null : this.zzc, zzr);
        zzny.zzag();
    }
}
