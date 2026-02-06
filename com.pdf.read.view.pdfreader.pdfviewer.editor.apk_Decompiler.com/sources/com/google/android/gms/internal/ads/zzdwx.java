package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzdwx implements Callable {
    public final /* synthetic */ zzavu zza;
    public final /* synthetic */ Context zzb;

    public /* synthetic */ zzdwx(zzavu zzavu, Context context) {
        this.zza = zzavu;
        this.zzb = context;
    }

    public final Object call() {
        return this.zza.zzc().zzf(this.zzb);
    }
}
