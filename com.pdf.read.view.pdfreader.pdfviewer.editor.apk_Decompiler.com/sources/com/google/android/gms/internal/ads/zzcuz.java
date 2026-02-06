package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.concurrent.Callable;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final /* synthetic */ class zzcuz implements Callable {
    public final /* synthetic */ zzcvb zza;
    public final /* synthetic */ C5537OooOoOO zzb;
    public final /* synthetic */ Bundle zzc;

    public /* synthetic */ zzcuz(zzcvb zzcvb, C5537OooOoOO oooOoOO, Bundle bundle) {
        this.zza = zzcvb;
        this.zzb = oooOoOO;
        this.zzc = bundle;
    }

    public final Object call() {
        return zzcvb.zza(this.zza, this.zzb, this.zzc);
    }
}
