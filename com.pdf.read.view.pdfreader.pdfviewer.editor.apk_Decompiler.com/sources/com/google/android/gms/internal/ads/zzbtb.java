package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzbtb extends zzbhv {
    final /* synthetic */ zzbtd zza;

    public /* synthetic */ zzbtb(zzbtd zzbtd, zzbtc zzbtc) {
        Objects.requireNonNull(zzbtd);
        this.zza = zzbtd;
    }

    public final void zze(zzbhj zzbhj) {
        zzbtd zzbtd = this.zza;
        zzbtd.zza.onCustomFormatAdLoaded(zzbtd.zzf(zzbhj));
    }
}
