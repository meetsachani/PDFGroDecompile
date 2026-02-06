package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.Callable;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONObject;

public final /* synthetic */ class zzdzp implements Callable {
    public final /* synthetic */ zzbvq zza;
    public final /* synthetic */ C5537OooOoOO zzb;
    public final /* synthetic */ C5537OooOoOO zzc;
    public final /* synthetic */ C5537OooOoOO zzd;

    public /* synthetic */ zzdzp(zzbvq zzbvq, C5537OooOoOO oooOoOO, C5537OooOoOO oooOoOO2, C5537OooOoOO oooOoOO3) {
        this.zza = zzbvq;
        this.zzb = oooOoOO;
        this.zzc = oooOoOO2;
        this.zzd = oooOoOO3;
    }

    public final Object call() {
        Bundle bundle;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcq)).booleanValue() && (bundle = this.zza.zzm) != null) {
            C3038OoooO.OooOO0O(bundle, zzdrr.HTTP_RESPONSE_READY.zza());
        }
        C5537OooOoOO oooOoOO = this.zzd;
        return new zzeaa((zzeae) this.zzb.get(), (JSONObject) this.zzc.get(), (zzbvs) oooOoOO.get());
    }
}
