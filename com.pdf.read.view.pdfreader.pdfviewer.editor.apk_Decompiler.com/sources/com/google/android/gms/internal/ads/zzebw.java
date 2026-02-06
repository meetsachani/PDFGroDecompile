package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

public final /* synthetic */ class zzebw implements Callable {
    public final /* synthetic */ zzeca zza;

    public /* synthetic */ zzebw(zzeca zzeca) {
        this.zza = zzeca;
    }

    public final Object call() {
        return this.zza.getWritableDatabase();
    }
}
