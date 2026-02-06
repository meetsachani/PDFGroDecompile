package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import java.util.Objects;

final class zzdvz extends InterstitialAdLoadCallback {
    final /* synthetic */ String zza;
    final /* synthetic */ zzdwf zzb;

    public zzdvz(zzdwf zzdwf, String str) {
        this.zza = str;
        Objects.requireNonNull(zzdwf);
        this.zzb = zzdwf;
    }

    public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
        this.zzb.zzl(zzdwf.zzk(loadAdError));
    }

    public final /* bridge */ /* synthetic */ void onAdLoaded(@NonNull Object obj) {
        this.zzb.zzg(this.zza, (InterstitialAd) obj);
    }
}
