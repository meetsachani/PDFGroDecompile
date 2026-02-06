package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

final class zzcjk implements zzfbt {
    private final zzcio zza;
    private Context zzb;
    private String zzc;

    public /* synthetic */ zzcjk(zzcio zzcio, zzcjs zzcjs) {
        this.zza = zzcio;
    }

    public final /* synthetic */ zzfbt zza(@Nullable String str) {
        this.zzc = str;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfbt zzb(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    public final zzfbu zzc() {
        zzhgz.zzc(this.zzb, Context.class);
        return new zzcjl(this.zza, this.zzb, this.zzc);
    }
}
