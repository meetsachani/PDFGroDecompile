package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final /* synthetic */ class zzevx implements Callable {
    public final /* synthetic */ C5537OooOoOO zza;
    public final /* synthetic */ C5537OooOoOO zzb;

    public /* synthetic */ zzevx(C5537OooOoOO oooOoOO, C5537OooOoOO oooOoOO2) {
        this.zza = oooOoOO;
        this.zzb = oooOoOO2;
    }

    public final Object call() {
        return new zzevz((String) this.zza.get(), (String) this.zzb.get());
    }
}
