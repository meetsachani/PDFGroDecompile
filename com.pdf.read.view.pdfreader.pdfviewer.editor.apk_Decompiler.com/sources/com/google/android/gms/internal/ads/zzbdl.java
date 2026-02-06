package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzv;

@Deprecated
public final class zzbdl {
    public static boolean zza(@Nullable zzbdt zzbdt, @Nullable zzbdq zzbdq, String... strArr) {
        if (zzbdq == null) {
            return false;
        }
        zzbdt.zze(zzbdq, zzv.zzD().elapsedRealtime(), strArr);
        return true;
    }
}
