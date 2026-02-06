package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

final class zzbjk implements zzbkf {
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        JSONObject zza;
        zzcfg zzcfg = (zzcfg) obj;
        zzbgd zzK = zzcfg.zzK();
        if (zzK == null || (zza = zzK.zza()) == null) {
            zzcfg.zze("nativeAdViewSignalsReady", new JSONObject());
        } else {
            zzcfg.zze("nativeAdViewSignalsReady", zza);
        }
    }
}
