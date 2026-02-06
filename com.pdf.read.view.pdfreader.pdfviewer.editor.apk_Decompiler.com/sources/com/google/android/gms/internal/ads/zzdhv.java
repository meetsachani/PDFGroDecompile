package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;

public final class zzdhv implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzdhv(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzdhv zza(zzhha zzhha, zzhha zzhha2) {
        return new zzdhv(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzddx((Context) this.zza.zzb(), new HashSet(), ((zzcrr) this.zzb).zzc());
    }
}
