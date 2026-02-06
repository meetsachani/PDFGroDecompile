package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.Callable;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONObject;

public final /* synthetic */ class zzdzo implements Callable {
    public final /* synthetic */ C5537OooOoOO zza;
    public final /* synthetic */ zzbvq zzb;
    public final /* synthetic */ C5537OooOoOO zzc;

    public /* synthetic */ zzdzo(C5537OooOoOO oooOoOO, zzbvq zzbvq, C5537OooOoOO oooOoOO2) {
        this.zza = oooOoOO;
        this.zzb = zzbvq;
        this.zzc = oooOoOO2;
    }

    public final Object call() {
        Bundle bundle;
        zzbvs zzbvs = (zzbvs) this.zza.get();
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcq)).booleanValue() && (bundle = this.zzb.zzm) != null) {
            bundle.putLong(zzdrr.GET_AD_DICTIONARY_SDKCORE_START.zza(), zzbvs.zzc());
            bundle.putLong(zzdrr.GET_AD_DICTIONARY_SDKCORE_END.zza(), zzbvs.zzb());
        }
        return new zzeah((JSONObject) this.zzc.get(), zzbvs);
    }
}
