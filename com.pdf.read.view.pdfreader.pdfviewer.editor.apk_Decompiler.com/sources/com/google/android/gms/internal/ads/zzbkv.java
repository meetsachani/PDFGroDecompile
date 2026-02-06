package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import com.ironsource.d9;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzbkv implements zzbkf {
    private final Object zza = new Object();
    private final Map zzb = new HashMap();

    public final void zza(Object obj, Map map) {
        zzbku zzbku;
        String str = (String) map.get("id");
        String str2 = (String) map.get(d9.f.e);
        String str3 = (String) map.get("fail_reason");
        String str4 = (String) map.get("fail_stack");
        String str5 = (String) map.get("result");
        if (true == TextUtils.isEmpty(str4)) {
            str3 = "Unknown Fail Reason.";
        }
        String concat = TextUtils.isEmpty(str4) ? "" : "\n".concat(String.valueOf(str4));
        synchronized (this.zza) {
            try {
                zzbku = (zzbku) this.zzb.remove(str);
                if (zzbku == null) {
                    int i = zze.zza;
                    zzo.zzj("Received result for unexpected method invocation: " + str);
                } else if (!TextUtils.isEmpty(str2)) {
                    zzbku.zza(str3 + concat);
                } else if (str5 == null) {
                    zzbku.zzb((JSONObject) null);
                } else {
                    JSONObject jSONObject = new JSONObject(str5);
                    if (zze.zzc()) {
                        zze.zza("Result GMSG: " + jSONObject.toString(2));
                    }
                    zzbku.zzb(jSONObject);
                }
            } catch (JSONException e) {
                zzbku.zza(e.getMessage());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C5537OooOoOO zzb(zzbnm zzbnm, String str, JSONObject jSONObject) {
        zzcak zzcak = new zzcak();
        zzv.zzr();
        String uuid = UUID.randomUUID().toString();
        zzc(uuid, new zzbkt(this, zzcak));
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", uuid);
            jSONObject2.put("args", jSONObject);
            zzbnm.zzp(str, jSONObject2);
        } catch (Exception e) {
            zzcak.zzd(e);
        }
        return zzcak;
    }

    public final void zzc(String str, zzbku zzbku) {
        synchronized (this.zza) {
            this.zzb.put(str, zzbku);
        }
    }
}
