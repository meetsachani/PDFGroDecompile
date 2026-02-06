package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONObject;

public final /* synthetic */ class zzcnl implements Runnable {
    public final /* synthetic */ JSONObject zza;
    public final /* synthetic */ zzcfg zzb;

    public /* synthetic */ zzcnl(JSONObject jSONObject, zzcfg zzcfg) {
        this.zza = jSONObject;
        this.zzb = zzcfg;
    }

    public final void run() {
        JSONObject jSONObject = this.zza;
        String OooO00o = OooOOO0.OooO00o("Calling AFMA_updateActiveView(", jSONObject.toString(), ")");
        int i = zze.zza;
        zzo.zze(OooO00o);
        this.zzb.zzp("AFMA_updateActiveView", jSONObject);
    }
}
