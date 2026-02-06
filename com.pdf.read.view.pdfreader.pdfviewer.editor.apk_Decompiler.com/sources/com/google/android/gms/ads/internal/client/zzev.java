package com.google.android.gms.ads.internal.client;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.OnAdInspectorClosedListener;

final class zzev extends zzdm {
    private zzev() {
        throw null;
    }

    public final void zze(@Nullable zze zze) {
        OnAdInspectorClosedListener zzb = zzey.zzf().zzm;
        if (zzb != null) {
            zzb.onAdInspectorClosed(zze == null ? null : new AdInspectorError(zze.zza, zze.zzb, zze.zzc));
        }
    }

    public /* synthetic */ zzev(zzex zzex) {
    }
}
