package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONException;
import org.json.JSONObject;

public final /* synthetic */ class zzbnb {
    public static void zza(zzbnc zzbnc, String str, Map map) {
        try {
            zzbnc.zze(str, zzbb.zzb().zzo(map));
        } catch (JSONException unused) {
            int i = zze.zza;
            zzo.zzj("Could not convert parameters to JSON.");
        }
    }

    public static void zzb(zzbnc zzbnc, String str, JSONObject jSONObject) {
        StringBuilder OooO0oo = OooOOO0.OooO0oo("(window.AFMA_ReceiveMessage || function() {})('", str, "',", jSONObject.toString(), ");");
        String sb = OooO0oo.toString();
        int i = zze.zza;
        zzo.zze("Dispatching AFMA event: ".concat(sb));
        zzbnc.zza(OooO0oo.toString());
    }

    public static void zzc(zzbnc zzbnc, String str, String str2) {
        zzbnc.zza(str + "(" + str2 + ");");
    }

    public static void zzd(zzbnc zzbnc, String str, JSONObject jSONObject) {
        zzbnc.zzb(str, jSONObject.toString());
    }
}
