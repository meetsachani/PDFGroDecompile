package com.google.android.gms.ads.internal.overlay;

import android.view.View;
import java.util.Objects;

final class zzf implements View.OnClickListener {
    final /* synthetic */ zzm zza;

    public zzf(zzm zzm) {
        Objects.requireNonNull(zzm);
        this.zza = zzm;
    }

    public final void onClick(View view) {
        zzm zzm = this.zza;
        zzm.zzn = 2;
        zzm.zzb.finish();
    }
}
