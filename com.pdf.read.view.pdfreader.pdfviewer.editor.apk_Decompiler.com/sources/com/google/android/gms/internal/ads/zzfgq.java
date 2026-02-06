package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzfgq {
    final /* synthetic */ zzfgs zza;
    private final Object zzb;
    @Nullable
    private final String zzc;
    private final C5537OooOoOO zzd;
    private final List zze;
    private final C5537OooOoOO zzf;

    public /* synthetic */ zzfgq(zzfgs zzfgs, Object obj, String str, C5537OooOoOO oooOoOO, List list, C5537OooOoOO oooOoOO2, zzfgr zzfgr) {
        this(zzfgs, obj, (String) null, oooOoOO, list, oooOoOO2);
    }

    public final zzfgg zza() {
        Object obj = this.zzb;
        String str = this.zzc;
        if (str == null) {
            str = this.zza.zzf(obj);
        }
        zzfgg zzfgg = new zzfgg(obj, str, this.zzf);
        this.zza.zzd.zza(zzfgg);
        C5537OooOoOO oooOoOO = this.zzd;
        zzfgo zzfgo = new zzfgo(this, zzfgg);
        zzgdy zzgdy = zzcaf.zzg;
        oooOoOO.addListener(zzfgo, zzgdy);
        zzgdn.zzr(zzfgg, new zzfgp(this, zzfgg), zzgdy);
        return zzfgg;
    }

    public final zzfgq zzb(Object obj) {
        return this.zza.zzb(obj, zza());
    }

    public final zzfgq zzc(Class cls, zzgcu zzgcu) {
        zzfgs zzfgs = this.zza;
        return new zzfgq(zzfgs, this.zzb, this.zzc, this.zzd, this.zze, zzgdn.zzf(this.zzf, cls, zzgcu, zzfgs.zzb));
    }

    public final zzfgq zzd(C5537OooOoOO oooOoOO) {
        return zzg(new zzfgn(oooOoOO), zzcaf.zzg);
    }

    public final zzfgq zze(zzfge zzfge) {
        return zzf(new zzfgm(zzfge));
    }

    public final zzfgq zzf(zzgcu zzgcu) {
        return zzg(zzgcu, this.zza.zzb);
    }

    public final zzfgq zzg(zzgcu zzgcu, Executor executor) {
        return new zzfgq(this.zza, this.zzb, this.zzc, this.zzd, this.zze, zzgdn.zzn(this.zzf, zzgcu, executor));
    }

    public final zzfgq zzh(String str) {
        return new zzfgq(this.zza, this.zzb, str, this.zzd, this.zze, this.zzf);
    }

    public final zzfgq zzi(long j, TimeUnit timeUnit) {
        zzfgs zzfgs = this.zza;
        return new zzfgq(zzfgs, this.zzb, this.zzc, this.zzd, this.zze, zzgdn.zzo(this.zzf, j, timeUnit, zzfgs.zzc));
    }

    private zzfgq(zzfgs zzfgs, Object obj, String str, C5537OooOoOO oooOoOO, List list, C5537OooOoOO oooOoOO2) {
        Objects.requireNonNull(zzfgs);
        this.zza = zzfgs;
        this.zzb = obj;
        this.zzc = str;
        this.zzd = oooOoOO;
        this.zze = list;
        this.zzf = oooOoOO2;
    }
}
