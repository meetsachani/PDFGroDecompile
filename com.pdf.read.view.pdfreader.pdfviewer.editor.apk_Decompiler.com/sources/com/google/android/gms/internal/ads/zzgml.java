package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Map;

public final class zzgml {
    private final Map zza;
    private final Map zzb;

    public /* synthetic */ zzgml(Map map, Map map2, zzgmk zzgmk) {
        this.zza = map;
        this.zzb = map2;
    }

    public static zzgmj zza() {
        return new zzgmj((zzgmk) null);
    }

    public final Enum zzb(Object obj) throws GeneralSecurityException {
        Enum enumR = (Enum) this.zzb.get(obj);
        if (enumR != null) {
            return enumR;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    public final Object zzc(Enum enumR) throws GeneralSecurityException {
        Object obj = this.zza.get(enumR);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(enumR)));
    }
}
