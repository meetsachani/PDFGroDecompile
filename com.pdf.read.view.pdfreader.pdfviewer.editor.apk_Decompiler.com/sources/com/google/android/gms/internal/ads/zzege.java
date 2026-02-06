package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

public final class zzege implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzege(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzege zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzege(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzegd((Context) this.zza.zzb(), (zzdhb) this.zzb.zzb(), (Executor) this.zzc.zzb());
    }
}
