package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;

final class zzcji implements zzfaf {
    private final zzcio zza;
    private Context zzb;
    private String zzc;
    private zzr zzd;

    public /* synthetic */ zzcji(zzcio zzcio, zzcjs zzcjs) {
        this.zza = zzcio;
    }

    public final /* bridge */ /* synthetic */ zzfaf zza(zzr zzr) {
        zzr.getClass();
        this.zzd = zzr;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfaf zzb(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfaf zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    public final zzfag zzd() {
        zzhgz.zzc(this.zzb, Context.class);
        zzhgz.zzc(this.zzc, String.class);
        zzhgz.zzc(this.zzd, zzr.class);
        return new zzcjj(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
