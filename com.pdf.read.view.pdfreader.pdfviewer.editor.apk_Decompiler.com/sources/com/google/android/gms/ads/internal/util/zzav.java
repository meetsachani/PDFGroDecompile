package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzdm;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;

final class zzav extends zzdm {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzay zzb;

    public zzav(zzay zzay, Context context) {
        this.zza = context;
        Objects.requireNonNull(zzay);
        this.zzb = zzay;
    }

    public final void zze(@Nullable zze zze) {
        if (zze != null) {
            this.zzb.zzi(this.zza, zze.zzb, true, true);
        }
    }
}
