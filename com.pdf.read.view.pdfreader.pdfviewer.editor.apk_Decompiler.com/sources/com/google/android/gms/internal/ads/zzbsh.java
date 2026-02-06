package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzn;
import com.google.android.gms.ads.internal.zzv;
import java.util.Objects;

final class zzbsh implements Runnable {
    final /* synthetic */ AdOverlayInfoParcel zza;
    final /* synthetic */ zzbsi zzb;

    public zzbsh(zzbsi zzbsi, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.zza = adOverlayInfoParcel;
        Objects.requireNonNull(zzbsi);
        this.zzb = zzbsi;
    }

    public final void run() {
        zzv.zzj();
        zzn.zza(this.zzb.zza, this.zza, true, (zzdsj) null);
    }
}
