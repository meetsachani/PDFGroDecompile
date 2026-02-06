package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzv;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzdzj {
    private final zzgdy zza;
    private final zzdyo zzb;
    private final zzhgl zzc;

    public zzdzj(zzgdy zzgdy, zzdyo zzdyo, zzhgl zzhgl) {
        this.zza = zzgdy;
        this.zzb = zzdyo;
        this.zzc = zzhgl;
    }

    private final C5537OooOoOO zzg(zzbvq zzbvq, zzdzi zzdzi, zzdzi zzdzi2, zzgcu zzgcu) {
        C5537OooOoOO oooOoOO;
        String str = zzbvq.zzd;
        zzv.zzr();
        if (zzs.zzD(str)) {
            oooOoOO = zzgdn.zzg(new zzdyx(1));
        } else {
            oooOoOO = zzgdn.zzf(zzdzi.zza(zzbvq), ExecutionException.class, new zzdzh(), this.zza);
        }
        zzgde zzw = zzgde.zzw(oooOoOO);
        zzdzf zzdzf = new zzdzf();
        zzgdy zzgdy = this.zza;
        return (zzgde) zzgdn.zzf((zzgde) zzgdn.zzn((zzgde) zzgdn.zzn(zzw, zzdzf, zzgdy), zzgcu, zzgdy), zzdyx.class, new zzdzg(this, zzdzi2, zzbvq, zzgcu), zzgdy);
    }

    public final C5537OooOoOO zze(zzbvq zzbvq) {
        zzdzc zzdzc = new zzdzc(zzbvq);
        zzdyo zzdyo = this.zzb;
        Objects.requireNonNull(zzdyo);
        return zzg(zzbvq, new zzdzd(zzdyo), new zzdze(this), zzdzc);
    }

    public final C5537OooOoOO zzf(zzbvq zzbvq) {
        return zzg(zzbvq, new zzdza(this), new zzdzb(this), new zzdyz());
    }
}
