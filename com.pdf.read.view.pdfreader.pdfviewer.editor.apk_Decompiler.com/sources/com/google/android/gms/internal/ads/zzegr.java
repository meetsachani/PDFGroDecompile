package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzbd;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzegr extends zzegq {
    private final zzche zza;
    private final zzcvf zzb;
    private final zzdbw zzc;
    private final zzehb zzd;
    private final zzedr zze;

    public zzegr(zzche zzche, zzcvf zzcvf, zzdbw zzdbw, zzehb zzehb, zzedr zzedr) {
        this.zza = zzche;
        this.zzb = zzcvf;
        this.zzc = zzdbw;
        this.zzd = zzehb;
        this.zze = zzedr;
    }

    public final C5537OooOoOO zzc(zzfcw zzfcw, Bundle bundle, zzfca zzfca, zzfcn zzfcn) {
        zzcvf zzcvf = this.zzb;
        zzcvf.zzk(zzfcw);
        zzcvf.zzg(bundle);
        zzcvf.zzh(new zzcuy(zzfcn, zzfca, this.zzd));
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzdR)).booleanValue()) {
            zzcvf.zze(this.zze);
        }
        zzcof zzc2 = this.zza.zzc();
        zzc2.zzd(zzcvf.zzl());
        zzc2.zzc(this.zzc);
        zzcse zzb2 = zzc2.zze().zzb();
        return zzb2.zzh(zzb2.zzi());
    }
}
