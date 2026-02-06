package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.ads.internal.client.zzbd;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final /* synthetic */ class zzcmm implements zzgcu {
    public final /* synthetic */ Uri.Builder zza;

    public /* synthetic */ zzcmm(Uri.Builder builder) {
        this.zza = builder;
    }

    public final C5537OooOoOO zza(Object obj) {
        zzbcv zzbcv = zzbde.zzkG;
        Uri.Builder builder = this.zza;
        builder.appendQueryParameter((String) zzbd.zzc().zzb(zzbcv), "12");
        return zzgdn.zzh(builder.toString());
    }
}
