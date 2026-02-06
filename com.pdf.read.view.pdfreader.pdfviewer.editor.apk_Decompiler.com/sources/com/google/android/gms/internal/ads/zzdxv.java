package com.google.android.gms.internal.ads;

import com.ironsource.qt;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONException;
import org.json.JSONObject;

public final /* synthetic */ class zzdxv implements zzgcu {
    public final /* synthetic */ String zza;

    public /* synthetic */ zzdxv(zzdyb zzdyb, String str) {
        this.zza = str;
    }

    public final C5537OooOoOO zza(Object obj) {
        String str = (String) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        String str2 = this.zza;
        try {
            jSONObject3.put("headers", new JSONObject());
            jSONObject3.put("body", str);
            jSONObject2.put("base_url", "");
            jSONObject2.put("signals", new JSONObject(str2));
            jSONObject.put("request", jSONObject2);
            jSONObject.put(qt.n, jSONObject3);
            jSONObject.put("flags", new JSONObject());
            return zzgdn.zzh(jSONObject);
        } catch (JSONException e) {
            throw new JSONException("Preloaded loader: ".concat(String.valueOf(e.getCause())));
        }
    }
}
