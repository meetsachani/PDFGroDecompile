package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzdiq {
    @Nullable
    private zzbgm zza;

    public zzdiq(zzdib zzdib) {
        this.zza = zzdib;
    }

    @Nullable
    public final synchronized zzbgm zza() {
        return this.zza;
    }

    public final synchronized void zzb(@Nullable zzbgm zzbgm) {
        this.zza = zzbgm;
    }
}
