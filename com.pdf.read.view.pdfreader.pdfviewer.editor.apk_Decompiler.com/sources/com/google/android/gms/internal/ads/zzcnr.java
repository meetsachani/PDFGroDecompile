package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzv;
import java.util.UUID;
import org.json.JSONObject;

public final class zzcnr implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzcnr(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzcnr zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzcnr(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        String str = (String) this.zzc.zzb();
        boolean equals = "native".equals(str);
        zzv.zzr();
        return new zzayz(UUID.randomUUID().toString(), ((zzchz) this.zza).zza(), str, (JSONObject) this.zzb.zzb(), false, equals);
    }
}
