package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.NativeCustomFormatAd;

public final class zzbtd {
    /* access modifiers changed from: private */
    public final NativeCustomFormatAd.OnCustomFormatAdLoadedListener zza;
    /* access modifiers changed from: private */
    @Nullable
    public final NativeCustomFormatAd.OnCustomClickListener zzb;
    @Nullable
    private NativeCustomFormatAd zzc;

    public zzbtd(NativeCustomFormatAd.OnCustomFormatAdLoadedListener onCustomFormatAdLoadedListener, @Nullable NativeCustomFormatAd.OnCustomClickListener onCustomClickListener) {
        this.zza = onCustomFormatAdLoadedListener;
        this.zzb = onCustomClickListener;
    }

    /* access modifiers changed from: private */
    public final synchronized NativeCustomFormatAd zzf(zzbhj zzbhj) {
        NativeCustomFormatAd nativeCustomFormatAd = this.zzc;
        if (nativeCustomFormatAd != null) {
            return nativeCustomFormatAd;
        }
        zzbte zzbte = new zzbte(zzbhj);
        this.zzc = zzbte;
        return zzbte;
    }

    @Nullable
    public final zzbht zza() {
        if (this.zzb == null) {
            return null;
        }
        return new zzbta(this, (zzbtc) null);
    }

    public final zzbhw zzb() {
        return new zzbtb(this, (zzbtc) null);
    }
}
