package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.Collections;
import java.util.Set;

public final class zzchs implements zzhgr {
    private final zzhha zza;

    private zzchs(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
    }

    public static zzchs zza(zzhha zzhha, zzhha zzhha2) {
        return new zzchs(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set singleton = ((Boolean) zzbd.zzc().zzb(zzbde.zzbP)).booleanValue() ? Collections.singleton(new zzddv((zzdup) this.zza.zzb(), zzffu.zzc())) : Collections.emptySet();
        zzhgz.zzb(singleton);
        return singleton;
    }
}
