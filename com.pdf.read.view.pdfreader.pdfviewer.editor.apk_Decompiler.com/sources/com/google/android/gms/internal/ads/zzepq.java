package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

public final class zzepq implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzepq(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzepq zza(zzhha zzhha, zzhha zzhha2) {
        return new zzepq(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfbz((Clock) this.zza.zzb(), (zzdsj) this.zzb.zzb());
    }
}
