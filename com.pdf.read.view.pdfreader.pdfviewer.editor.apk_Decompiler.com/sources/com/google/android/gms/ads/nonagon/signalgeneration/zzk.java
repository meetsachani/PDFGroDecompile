package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;

public final /* synthetic */ class zzk implements Runnable {
    public final /* synthetic */ zzo zza;
    public final /* synthetic */ Object zzb;
    public final /* synthetic */ Pair zzc;

    public /* synthetic */ zzk(zzo zzo, Object obj, Pair pair) {
        this.zza = zzo;
        this.zzb = obj;
        this.zzc = pair;
    }

    public final void run() {
        zzo.zzb(this.zza, this.zzb, this.zzc);
    }
}
