package com.google.android.gms.ads;

import com.google.android.gms.internal.ads.zzbun;

public final /* synthetic */ class zze implements Runnable {
    public final /* synthetic */ BaseAdView zza;

    public /* synthetic */ zze(BaseAdView baseAdView) {
        this.zza = baseAdView;
    }

    public final void run() {
        BaseAdView baseAdView = this.zza;
        try {
            baseAdView.zza.zzm();
        } catch (IllegalStateException e) {
            zzbun.zza(baseAdView.getContext()).zzh(e, "BaseAdView.destroy");
        }
    }
}
