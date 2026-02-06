package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.Objects;

final class zzeea implements zzdgn {
    final /* synthetic */ zzedp zza;
    final /* synthetic */ zzfca zzb;

    public zzeea(zzeeb zzeeb, zzedp zzedp, zzfca zzfca) {
        this.zza = zzedp;
        this.zzb = zzfca;
        Objects.requireNonNull(zzeeb);
    }

    @Nullable
    public final zzfca zza() {
        return this.zzb;
    }

    public final void zzb(boolean z, Context context, @Nullable zzcwl zzcwl) throws zzdgm {
        try {
            zzfdu zzfdu = (zzfdu) this.zza.zzb;
            zzfdu.zzv(z);
            zzfdu.zzw(context);
        } catch (zzfdd e) {
            throw new zzdgm(e.getCause());
        }
    }
}
