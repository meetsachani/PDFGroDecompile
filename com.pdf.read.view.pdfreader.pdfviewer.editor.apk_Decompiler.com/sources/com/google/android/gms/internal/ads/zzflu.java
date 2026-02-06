package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

final class zzflu extends TimerTask {
    final /* synthetic */ Timer zza;
    final /* synthetic */ zzflw zzb;
    final /* synthetic */ zzcfx zzc;

    public zzflu(zzflw zzflw, zzcfx zzcfx, Timer timer) {
        this.zzc = zzcfx;
        this.zza = timer;
        Objects.requireNonNull(zzflw);
        this.zzb = zzflw;
    }

    public final void run() {
        this.zzb.zzh();
        zzcfy.zzaI(this.zzc.zza, true);
        this.zza.cancel();
    }
}
