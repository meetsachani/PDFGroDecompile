package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Strings;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzeop implements zzeuc {
    @Nullable
    private final zzeyy zza;

    public zzeop(@Nullable zzeyy zzeyy) {
        this.zza = zzeyy;
    }

    public final int zza() {
        return 15;
    }

    public final C5537OooOoOO zzb() {
        zzeyy zzeyy = this.zza;
        if (zzeyy == null) {
            return zzgdn.zzh(new zzeoo((String) null));
        }
        String zza2 = zzeyy.zza();
        return Strings.isEmptyOrWhitespace(zza2) ? zzgdn.zzh(new zzeoo((String) null)) : zzgdn.zzh(new zzeoo(zza2));
    }
}
