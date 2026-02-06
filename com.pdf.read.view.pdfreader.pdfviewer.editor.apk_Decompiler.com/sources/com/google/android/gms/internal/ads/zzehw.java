package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public final class zzehw implements zzedo {
    private final Map zza = new HashMap();
    private final zzdpz zzb;

    public zzehw(zzdpz zzdpz) {
        this.zzb = zzdpz;
    }

    @Nullable
    public final zzedp zza(String str, JSONObject jSONObject) throws zzfdd {
        zzedp zzedp;
        synchronized (this) {
            try {
                Map map = this.zza;
                zzedp = (zzedp) map.get(str);
                if (zzedp == null) {
                    zzedp = new zzedp(this.zzb.zzc(str, jSONObject), new zzefe(), str);
                    map.put(str, zzedp);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzedp;
    }
}
