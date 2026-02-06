package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

final class zzeot {
    public final C5537OooOoOO zza;
    private final long zzb;
    private final Clock zzc;

    public zzeot(C5537OooOoOO oooOoOO, long j, Clock clock) {
        this.zza = oooOoOO;
        this.zzc = clock;
        this.zzb = clock.elapsedRealtime() + j;
    }

    public final boolean zza() {
        return this.zzb < this.zzc.elapsedRealtime();
    }
}
