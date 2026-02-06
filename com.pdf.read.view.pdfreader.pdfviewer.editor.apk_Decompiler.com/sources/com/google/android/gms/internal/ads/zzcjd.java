package com.google.android.gms.internal.ads;

import android.content.Context;

final class zzcjd implements zzdtt {
    private final zzcio zza;
    private Context zzb;
    private zzble zzc;

    public /* synthetic */ zzcjd(zzcio zzcio, zzcjs zzcjs) {
        this.zza = zzcio;
    }

    public final /* bridge */ /* synthetic */ zzdtt zza(zzble zzble) {
        zzble.getClass();
        this.zzc = zzble;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdtt zzb(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    public final zzdtu zzc() {
        zzhgz.zzc(this.zzb, Context.class);
        zzhgz.zzc(this.zzc, zzble.class);
        return new zzcje(this.zza, this.zzb, this.zzc);
    }
}
