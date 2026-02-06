package com.google.android.gms.ads.preload;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.internal.client.zzcg;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzea;
import java.util.Objects;

final class zza extends zzcg {
    final /* synthetic */ PreloadCallbackV2 zza;

    public zza(zzb zzb, PreloadCallbackV2 preloadCallbackV2) {
        this.zza = preloadCallbackV2;
        Objects.requireNonNull(zzb);
    }

    public final void zze(String str, zze zze) {
        this.zza.onAdFailedToPreload(str, zze.zzb());
    }

    public final void zzf(String str, @Nullable zzea zzea) {
        this.zza.onAdPreloaded(str, ResponseInfo.zza(zzea));
    }

    public final void zzg(String str) {
        this.zza.onAdsExhausted(str);
    }
}
