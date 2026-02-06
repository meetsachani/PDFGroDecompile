package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

final class zzbjl implements zzbkf {
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        JSONObject zzb;
        zzcfg zzcfg = (zzcfg) obj;
        zzbgd zzK = zzcfg.zzK();
        if (zzK == null || (zzb = zzK.zzb()) == null) {
            zzcfg.zze("nativeClickMetaReady", new JSONObject());
        } else {
            zzcfg.zze("nativeClickMetaReady", zzb);
        }
    }
}
