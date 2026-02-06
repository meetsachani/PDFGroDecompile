package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

final class zzmz implements Runnable {
    final /* synthetic */ zzr zza;
    final /* synthetic */ zzny zzb;

    public zzmz(zzny zzny, zzr zzr) {
        this.zza = zzr;
        this.zzb = zzny;
    }

    public final void run() {
        zzny zzny = this.zzb;
        zzgl zzi = zzny.zzb;
        if (zzi == null) {
            C5436HISPj7KHQ7.OooO0o(zzny.zzu, "Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            zzr zzr = this.zza;
            Preconditions.checkNotNull(zzr);
            zzi.zzs(zzr);
        } catch (RemoteException e) {
            this.zzb.zzu.zzaW().zze().zzb("Failed to reset data on the service: remote exception", e);
        }
        this.zzb.zzag();
    }
}
