package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONArray;
import org.json.JSONObject;

public final class zzdmh {
    private final Executor zza;
    private final zzdmc zzb;
    private final zzdsd zzc;

    public zzdmh(Executor executor, zzdmc zzdmc, zzdsd zzdsd) {
        this.zza = executor;
        this.zzb = zzdmc;
        this.zzc = zzdsd;
    }

    public final C5537OooOoOO zza(JSONObject jSONObject, String str) {
        C5537OooOoOO oooOoOO;
        JSONArray optJSONArray = jSONObject.optJSONArray("custom_assets");
        if (optJSONArray == null) {
            return zzgdn.zzh(Collections.emptyList());
        }
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcx)).booleanValue()) {
            C3038OoooO.OooOO0O(this.zzc.zza(), zzdrr.NATIVE_ASSETS_LOADING_CUSTOM_START.zza());
        }
        ArrayList arrayList = new ArrayList();
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject == null) {
                oooOoOO = zzgdn.zzh((Object) null);
            } else {
                String optString = optJSONObject.optString("name");
                if (optString == null) {
                    oooOoOO = zzgdn.zzh((Object) null);
                } else {
                    String optString2 = optJSONObject.optString("type");
                    oooOoOO = "string".equals(optString2) ? zzgdn.zzh(new zzdmg(optString, optJSONObject.optString("string_value"))) : "image".equals(optString2) ? zzgdn.zzm(this.zzb.zze(optJSONObject, "image_value", (zzdrr) null), new zzdme(optString), this.zza) : zzgdn.zzh((Object) null);
                }
            }
            arrayList.add(oooOoOO);
        }
        return zzgdn.zzm(zzgdn.zzd(arrayList), new zzdmf(), this.zza);
    }
}
