package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbvq;
import com.google.android.gms.internal.ads.zzdxo;
import com.google.android.gms.internal.ads.zzgcu;
import com.google.android.gms.internal.ads.zzgdn;
import java.util.concurrent.Executor;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzbi implements zzgcu {
    private final Executor zza;
    private final zzdxo zzb;

    public zzbi(Executor executor, zzdxo zzdxo) {
        this.zza = executor;
        this.zzb = zzdxo;
    }

    public final /* bridge */ /* synthetic */ C5537OooOoOO zza(Object obj) throws Exception {
        zzbvq zzbvq = (zzbvq) obj;
        return zzgdn.zzn(this.zzb.zzc(zzbvq), new zzbh(zzbvq), this.zza);
    }
}
