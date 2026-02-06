package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ShowFirstParty;

@ShowFirstParty
public final class zzfot {
    private final Context zza;
    private final Looper zzb;

    public zzfot(@NonNull Context context, @NonNull Looper looper) {
        this.zza = context;
        this.zzb = looper;
    }

    public final void zza(@NonNull String str) {
        zzfpe zza2 = zzfph.zza();
        Context context = this.zza;
        zza2.zza(context.getPackageName());
        zza2.zzc(2);
        zzfpb zza3 = zzfpd.zza();
        zza3.zza(str);
        zza3.zzb(2);
        zza2.zzb(zza3);
        new zzfou(context, this.zzb, (zzfph) zza2.zzbr()).zza();
    }
}
