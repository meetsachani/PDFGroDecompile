package com.google.android.gms.internal.ads;

import okhttp3.internal.http2.Settings;

final class zzgyq {
    private final Object zza;
    private final int zzb;

    public zzgyq(Object obj, int i) {
        this.zza = obj;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgyq)) {
            return false;
        }
        zzgyq zzgyq = (zzgyq) obj;
        return this.zza == zzgyq.zza && this.zzb == zzgyq.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.zzb;
    }
}
