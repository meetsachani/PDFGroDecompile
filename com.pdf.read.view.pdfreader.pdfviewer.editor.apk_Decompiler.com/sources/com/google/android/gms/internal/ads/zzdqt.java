package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.Collections;
import java.util.Set;

public final class zzdqt implements zzhgr {
    private final zzhha zza;

    private zzdqt(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha2;
    }

    public static zzdqt zza(zzhha zzhha, zzhha zzhha2) {
        return new zzdqt(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgdy zzc = zzffu.zzc();
        Set singleton = ((Boolean) zzbd.zzc().zzb(zzbde.zzft)).booleanValue() ? Collections.singleton(new zzddv(((zzdrm) this.zza).zzb(), zzc)) : Collections.emptySet();
        zzhgz.zzb(singleton);
        return singleton;
    }
}
