package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdh;

public final class zzke {
    final Context zza;
    @Nullable
    String zzb;
    @Nullable
    String zzc;
    @Nullable
    String zzd;
    @Nullable
    Boolean zze;
    long zzf;
    @Nullable
    zzdh zzg;
    boolean zzh = true;
    @Nullable
    final Long zzi;
    @Nullable
    String zzj;

    public zzke(Context context, @Nullable zzdh zzdh, @Nullable Long l) {
        Preconditions.checkNotNull(context);
        Context applicationContext = context.getApplicationContext();
        Preconditions.checkNotNull(applicationContext);
        this.zza = applicationContext;
        this.zzi = l;
        if (zzdh != null) {
            this.zzg = zzdh;
            this.zzb = zzdh.zzf;
            this.zzc = zzdh.zze;
            this.zzd = zzdh.zzd;
            this.zzh = zzdh.zzc;
            this.zzf = zzdh.zzb;
            this.zzj = zzdh.zzh;
            Bundle bundle = zzdh.zzg;
            if (bundle != null) {
                this.zze = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
