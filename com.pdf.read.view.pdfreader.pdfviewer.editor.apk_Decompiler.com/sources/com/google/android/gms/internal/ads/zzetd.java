package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.List;
import java.util.concurrent.Callable;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONArray;
import org.json.JSONObject;

public final /* synthetic */ class zzetd implements Callable {
    public final /* synthetic */ List zza;
    public final /* synthetic */ Bundle zzb;

    public /* synthetic */ zzetd(List list, Bundle bundle) {
        this.zza = list;
        this.zzb = bundle;
    }

    public final Object call() {
        int i = zzeti.zzb;
        JSONArray jSONArray = new JSONArray();
        for (C5537OooOoOO oooOoOO : this.zza) {
            if (((JSONObject) oooOoOO.get()) != null) {
                jSONArray.put(oooOoOO.get());
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return new zzetj(jSONArray.toString(), this.zzb);
    }
}
