package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

final class zznl implements Runnable {
    final /* synthetic */ zzr zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzbh zzc;
    final /* synthetic */ zzny zzd;

    public zznl(zzny zzny, boolean z, zzr zzr, boolean z2, zzbh zzbh, String str) {
        this.zza = zzr;
        this.zzb = z2;
        this.zzc = zzbh;
        this.zzd = zzny;
    }

    public final void run() {
        zzny zzny = this.zzd;
        zzgl zzi = zzny.zzb;
        if (zzi == null) {
            C5436HISPj7KHQ7.OooO0o(zzny.zzu, "Discarding data. Failed to send event to service");
            return;
        }
        zzr zzr = this.zza;
        Preconditions.checkNotNull(zzr);
        zzny.zzP(zzi, this.zzb ? null : this.zzc, zzr);
        zzny.zzag();
    }
}
