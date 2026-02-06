package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzb;
import java.util.concurrent.Callable;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONObject;

public final /* synthetic */ class zzefw implements Callable {
    public final /* synthetic */ zzegb zza;
    public final /* synthetic */ C5537OooOoOO zzb;
    public final /* synthetic */ C5537OooOoOO zzc;
    public final /* synthetic */ zzfcn zzd;
    public final /* synthetic */ zzfca zze;
    public final /* synthetic */ JSONObject zzf;
    public final /* synthetic */ zzb zzg;
    public final /* synthetic */ zzbya zzh;

    public /* synthetic */ zzefw(zzegb zzegb, C5537OooOoOO oooOoOO, C5537OooOoOO oooOoOO2, zzfcn zzfcn, zzfca zzfca, JSONObject jSONObject, zzb zzb2, zzbya zzbya) {
        this.zza = zzegb;
        this.zzb = oooOoOO;
        this.zzc = oooOoOO2;
        this.zzd = zzfcn;
        this.zze = zzfca;
        this.zzf = jSONObject;
        this.zzg = zzb2;
        this.zzh = zzbya;
    }

    public final Object call() {
        return zzegb.zzc(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh);
    }
}
