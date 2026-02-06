package com.google.android.gms.internal.ads;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final /* synthetic */ class zzdzc implements zzgcu {
    public final /* synthetic */ zzbvq zza;

    public /* synthetic */ zzdzc(zzbvq zzbvq) {
        this.zza = zzbvq;
    }

    public final C5537OooOoOO zza(Object obj) {
        String str = new String(zzgbg.zzb((InputStream) obj), StandardCharsets.UTF_8);
        zzbvq zzbvq = this.zza;
        zzbvq.zzj = str;
        return zzgdn.zzh(zzbvq);
    }
}
