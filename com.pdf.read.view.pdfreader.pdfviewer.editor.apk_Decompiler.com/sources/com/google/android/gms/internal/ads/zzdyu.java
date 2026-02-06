package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.Map;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzdyu implements zzdyw {
    private final Map zza;
    private final zzgdy zzb;
    /* access modifiers changed from: private */
    public final zzcyy zzc;

    public zzdyu(Map map, zzgdy zzgdy, zzcyy zzcyy) {
        this.zza = map;
        this.zzb = zzgdy;
        this.zzc = zzcyy;
    }

    public final C5537OooOoOO zzc(zzbvq zzbvq) {
        this.zzc.zzdn(zzbvq);
        C5537OooOoOO zzg = zzgdn.zzg(new zzdwm(3));
        for (String trim : ((String) zzbd.zzc().zzb(zzbde.zziD)).split(",")) {
            zzhhg zzhhg = (zzhhg) this.zza.get(trim.trim());
            if (zzhhg != null) {
                zzg = zzgdn.zzf(zzg, zzdwm.class, new zzdys(zzhhg, zzbvq), this.zzb);
            }
        }
        zzgdn.zzr(zzg, new zzdyt(this), zzcaf.zzg);
        return zzg;
    }
}
