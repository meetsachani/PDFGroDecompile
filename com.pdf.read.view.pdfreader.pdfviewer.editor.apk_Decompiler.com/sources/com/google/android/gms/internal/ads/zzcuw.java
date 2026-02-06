package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.ArrayList;

final class zzcuw implements zzcxm, zzcwt {
    private final zzfca zza;

    public zzcuw(Context context, zzfca zzfca, zzbtv zzbtv) {
        this.zza = zzfca;
    }

    public final void zzdj(@Nullable Context context) {
    }

    public final void zzdl(@Nullable Context context) {
    }

    public final void zzdm(@Nullable Context context) {
    }

    public final void zzu() {
        zzbtw zzbtw = this.zza.zzad;
        if (zzbtw != null && zzbtw.zza) {
            ArrayList arrayList = new ArrayList();
            String str = zzbtw.zzb;
            if (!str.isEmpty()) {
                arrayList.add(str);
            }
        }
    }
}
