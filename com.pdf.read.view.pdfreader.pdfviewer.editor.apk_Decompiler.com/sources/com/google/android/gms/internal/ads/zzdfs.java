package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

public final class zzdfs implements zzhgr {
    private final zzhha zza;

    private zzdfs(zzdff zzdff, zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzdfs zza(zzdff zzdff, zzhha zzhha) {
        return new zzdfs(zzdff, zzhha);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set singleton = Collections.singleton(new zzddv((zzcur) this.zza.zzb(), zzcaf.zzg));
        zzhgz.zzb(singleton);
        return singleton;
    }
}
