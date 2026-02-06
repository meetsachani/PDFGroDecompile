package com.google.android.gms.internal.ads;

import android.content.Context;

public final class zzgp implements zzgi {
    private final Context zza;
    private final zzgi zzb;

    public zzgp(Context context) {
        zzgr zzgr = new zzgr();
        this.zza = context.getApplicationContext();
        this.zzb = zzgr;
    }

    public final /* bridge */ /* synthetic */ zzgj zza() {
        return new zzgq(this.zza, this.zzb.zza());
    }
}
