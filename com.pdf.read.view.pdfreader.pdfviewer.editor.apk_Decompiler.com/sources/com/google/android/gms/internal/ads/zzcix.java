package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;

final class zzcix implements zzeyo {
    private final zzcio zza;
    private Context zzb;
    private String zzc;
    private zzr zzd;

    public /* synthetic */ zzcix(zzcio zzcio, zzcjs zzcjs) {
        this.zza = zzcio;
    }

    public final /* bridge */ /* synthetic */ zzeyo zza(zzr zzr) {
        zzr.getClass();
        this.zzd = zzr;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzeyo zzb(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzeyo zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    public final zzeyp zzd() {
        zzhgz.zzc(this.zzb, Context.class);
        zzhgz.zzc(this.zzc, String.class);
        zzhgz.zzc(this.zzd, zzr.class);
        return new zzciy(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
