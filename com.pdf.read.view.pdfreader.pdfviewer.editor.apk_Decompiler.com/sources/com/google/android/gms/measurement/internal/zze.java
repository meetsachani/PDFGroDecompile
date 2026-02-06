package com.google.android.gms.measurement.internal;

import android.text.TextUtils;

final class zze {
    private final zzju zza;

    public zze(zzju zzju) {
        this.zza = zzju;
    }

    public static zze zza(String str) {
        return new zze((TextUtils.isEmpty(str) || str.length() > 1) ? zzju.UNINITIALIZED : zzjx.zzg(str.charAt(0)));
    }

    public final zzju zzb() {
        return this.zza;
    }

    public final String zzc() {
        return String.valueOf(zzjx.zza(this.zza));
    }
}
