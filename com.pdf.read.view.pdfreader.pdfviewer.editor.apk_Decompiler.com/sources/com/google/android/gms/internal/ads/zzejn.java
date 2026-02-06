package com.google.android.gms.internal.ads;

import android.view.View;
import com.google.android.gms.ads.internal.zzg;
import java.util.Objects;

final class zzejn implements zzg {
    final /* synthetic */ zzdfc zza;

    public zzejn(zzejo zzejo, zzdfc zzdfc) {
        this.zza = zzdfc;
        Objects.requireNonNull(zzejo);
    }

    public final void zza(View view) {
    }

    public final void zzb() {
        this.zza.zzb().onAdClicked();
    }

    public final void zzc() {
        zzdfc zzdfc = this.zza;
        zzdfc.zzc().zza();
        zzdfc.zzf().zza();
    }
}
