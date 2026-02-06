package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.zzu;
import com.google.android.gms.ads.internal.util.client.zzv;
import com.google.android.gms.internal.ads.zzcaf;
import com.google.android.gms.internal.ads.zzfjp;
import com.google.android.gms.internal.ads.zzfjq;

public final class zzbw extends zzb {
    private final zzu zza;
    private final String zzb;
    @Nullable
    private final zzv zzc;

    public zzbw(Context context, String str, String str2, @Nullable zzfjq zzfjq, @Nullable zzv zzv) {
        this.zza = new zzu(context, com.google.android.gms.ads.internal.zzv.zzr().zzc(context, str));
        this.zzb = str2;
        this.zzc = zzv;
    }

    public final void zza() {
        zzv zzv = this.zzc;
        if (zzv != null) {
            new zzfjp(zzv.zzb(), this.zza, zzcaf.zze, (zzfjq) null).zzd(this.zzb);
            return;
        }
        this.zza.zza(this.zzb);
    }
}
