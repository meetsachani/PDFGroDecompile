package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

public final class zzdhc implements zzhgr {
    private final zzhha zza;

    private zzdhc(zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzdhc zza(zzhha zzhha) {
        return new zzdhc(zzhha);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set singleton = ((zzdgz) this.zza).zzc().zze() != null ? Collections.singleton("banner") : Collections.emptySet();
        zzhgz.zzb(singleton);
        return singleton;
    }
}
