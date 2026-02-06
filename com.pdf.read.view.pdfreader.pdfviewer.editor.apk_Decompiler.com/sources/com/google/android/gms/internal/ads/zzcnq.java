package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import org.json.JSONObject;

public final class zzcnq implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzcnq(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha3;
    }

    public static zzcnq zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzcnq(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set emptySet = ((JSONObject) this.zzb.zzb()) == null ? Collections.emptySet() : Collections.singleton(new zzddv((zzcnn) this.zza.zzb(), zzffu.zzc()));
        zzhgz.zzb(emptySet);
        return emptySet;
    }
}
