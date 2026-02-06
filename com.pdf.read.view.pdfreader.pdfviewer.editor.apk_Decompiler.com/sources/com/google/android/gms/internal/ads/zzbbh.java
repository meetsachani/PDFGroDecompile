package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzbbh implements zzazw {
    final /* synthetic */ zzbbk zza;

    public zzbbh(zzbbk zzbbk) {
        Objects.requireNonNull(zzbbk);
        this.zza = zzbbk;
    }

    public final void zza(boolean z) {
        if (z) {
            this.zza.zzl();
        } else {
            zzbbk.zzh(this.zza);
        }
    }
}
