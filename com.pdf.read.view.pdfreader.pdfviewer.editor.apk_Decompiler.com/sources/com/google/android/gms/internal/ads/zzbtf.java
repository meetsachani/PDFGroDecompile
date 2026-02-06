package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nativead.NativeAd;

public final class zzbtf extends zzbic {
    private final NativeAd.OnNativeAdLoadedListener zza;

    public zzbtf(NativeAd.OnNativeAdLoadedListener onNativeAdLoadedListener) {
        this.zza = onNativeAdLoadedListener;
    }

    public final void zze(zzbij zzbij) {
        this.zza.onNativeAdLoaded(new zzbsz(zzbij));
    }
}
