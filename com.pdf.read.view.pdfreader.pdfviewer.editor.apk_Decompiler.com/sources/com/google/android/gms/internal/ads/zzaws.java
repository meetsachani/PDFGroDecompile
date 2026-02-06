package com.google.android.gms.internal.ads;

import java.util.HashMap;

public final class zzaws extends zzauk {
    public Long zza;
    public Long zzb;

    public zzaws() {
    }

    public final HashMap zzb() {
        HashMap hashMap = new HashMap();
        hashMap.put(0, this.zza);
        hashMap.put(1, this.zzb);
        return hashMap;
    }

    public zzaws(String str) {
        HashMap zza2 = zzauk.zza(str);
        if (zza2 != null) {
            this.zza = (Long) zza2.get(0);
            this.zzb = (Long) zza2.get(1);
        }
    }
}
