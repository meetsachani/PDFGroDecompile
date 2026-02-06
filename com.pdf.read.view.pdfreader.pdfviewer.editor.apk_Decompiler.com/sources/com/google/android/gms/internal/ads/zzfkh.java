package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbm;
import com.google.android.gms.ads.internal.client.zzbx;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.util.client.zzo;
import java.util.Objects;

final class zzfkh extends zzbm {
    final /* synthetic */ zzgeh zza;
    final /* synthetic */ zzbx zzb;
    final /* synthetic */ zzfki zzc;

    public zzfkh(zzfki zzfki, zzgeh zzgeh, zzbx zzbx) {
        this.zza = zzgeh;
        this.zzb = zzbx;
        Objects.requireNonNull(zzfki);
        this.zzc = zzfki;
    }

    public final void zzb(zze zze) {
        String loadAdError = zze.zzb().toString();
        zzfki zzfki = this.zzc;
        String str = zzfki.zze.zza;
        zzo.zzj("Failed to load interstitial ad with error: " + loadAdError + " for ad unit: " + str);
        zzfki.zzL(zze);
    }

    public final void zzc() {
        Objects.requireNonNull(this.zzc);
        zzfkb.zza(this.zzb, this.zza);
    }
}
