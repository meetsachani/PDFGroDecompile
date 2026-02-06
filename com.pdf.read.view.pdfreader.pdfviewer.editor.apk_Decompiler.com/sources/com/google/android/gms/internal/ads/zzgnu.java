package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

public final class zzgnu {
    private static final zzgnu zza = new zzgnu();
    private final Map zzb = new HashMap();

    public static zzgnu zzb() {
        return zza;
    }

    public final synchronized zzgfm zza(String str) throws GeneralSecurityException {
        Map map;
        map = this.zzb;
        if (map.containsKey("AES128_GCM")) {
        } else {
            throw new GeneralSecurityException("Name AES128_GCM does not exist");
        }
        return (zzgfm) map.get("AES128_GCM");
    }

    public final synchronized void zzc(String str, zzgfm zzgfm) throws GeneralSecurityException {
        try {
            Map map = this.zzb;
            if (!map.containsKey(str)) {
                map.put(str, zzgfm);
            } else if (!((zzgfm) map.get(str)).equals(zzgfm)) {
                String valueOf = String.valueOf(map.get(str));
                String valueOf2 = String.valueOf(zzgfm);
                throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + valueOf + "), cannot insert " + valueOf2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzd(Map map) throws GeneralSecurityException {
        for (Map.Entry entry : map.entrySet()) {
            zzc((String) entry.getKey(), (zzgfm) entry.getValue());
        }
    }
}
