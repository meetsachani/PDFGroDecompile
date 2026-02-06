package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import java.util.Objects;

final class zzdwc extends AdListener {
    final /* synthetic */ zzdwf zza;

    public zzdwc(zzdwf zzdwf) {
        Objects.requireNonNull(zzdwf);
        this.zza = zzdwf;
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.zza.zzl(zzdwf.zzk(loadAdError));
    }
}
