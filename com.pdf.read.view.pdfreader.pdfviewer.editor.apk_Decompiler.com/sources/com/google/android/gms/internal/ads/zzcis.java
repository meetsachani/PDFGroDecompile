package com.google.android.gms.internal.ads;

import android.content.Context;

final class zzcis implements zzexa {
    private final zzcio zza;
    private Context zzb;
    private String zzc;

    public /* synthetic */ zzcis(zzcio zzcio, zzcjs zzcjs) {
        this.zza = zzcio;
    }

    public final /* bridge */ /* synthetic */ zzexa zza(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzexa zzb(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    public final zzexb zzc() {
        zzhgz.zzc(this.zzb, Context.class);
        zzhgz.zzc(this.zzc, String.class);
        return new zzcit(this.zza, this.zzb, this.zzc);
    }
}
