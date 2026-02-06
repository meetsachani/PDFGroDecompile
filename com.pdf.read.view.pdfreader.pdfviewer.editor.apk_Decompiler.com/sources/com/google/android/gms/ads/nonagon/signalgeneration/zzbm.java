package com.google.android.gms.ads.nonagon.signalgeneration;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.internal.ads.zzdep;

public final class zzbm implements zzdep {
    private final zzb zza;
    private final int zzb;
    @Nullable
    private final String zzc;

    public zzbm(zzb zzb2, int i, @Nullable String str) {
        this.zza = zzb2;
        this.zzb = i;
        this.zzc = str;
    }

    public final void zze(@Nullable zzbk zzbk) {
        if (zzbk != null && this.zzb == 2 && !TextUtils.isEmpty(this.zzc)) {
            zzs.zzh(new zzbl(this, zzbk));
        }
    }

    public final void zzf(@Nullable String str) {
    }
}
