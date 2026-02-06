package com.google.android.gms.ads.internal.client;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.OnPaidEventListener;

public final class zzfu extends zzds {
    @Nullable
    private final OnPaidEventListener zza;

    public zzfu(@Nullable OnPaidEventListener onPaidEventListener) {
        this.zza = onPaidEventListener;
    }

    public final void zze(zzt zzt) {
        OnPaidEventListener onPaidEventListener = this.zza;
        if (onPaidEventListener != null) {
            onPaidEventListener.onPaidEvent(AdValue.zza(zzt.zzb, zzt.zzc, zzt.zzd));
        }
    }

    public final boolean zzf() {
        return this.zza == null;
    }
}
