package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.zzv;
import java.util.List;

public final class zzdeh {
    private final List zza;
    private final zzfjy zzb;
    @Nullable
    private final zzv zzc;
    private boolean zzd;

    public zzdeh(zzfca zzfca, zzfjy zzfjy) {
        this.zza = zzfca.zzp;
        this.zzb = zzfjy;
        this.zzc = zzfca.zzax;
    }

    public final void zza() {
        if (!this.zzd) {
            this.zzb.zze(this.zza, this.zzc);
            this.zzd = true;
        }
    }
}
