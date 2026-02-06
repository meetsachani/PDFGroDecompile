package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zzac;

public final class zzdjv {
    private final zzdsj zza;

    public zzdjv(zzdsj zzdsj) {
        this.zza = zzdsj;
    }

    public final void zza(@Nullable View view, zzfca zzfca) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zznn)).booleanValue() && view != null) {
            String str = true != zzac.zza(view) ? "0" : "1";
            zzdsi zza2 = this.zza.zza();
            zza2.zzb("action", "hcp");
            zza2.zzb("hcp", str);
            zza2.zzc(zzfca);
            zza2.zzj();
        }
    }
}
