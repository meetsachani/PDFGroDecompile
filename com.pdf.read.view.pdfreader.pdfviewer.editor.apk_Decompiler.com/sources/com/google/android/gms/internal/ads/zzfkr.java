package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;

public final class zzfkr {
    /* access modifiers changed from: private */
    public final String zza;
    /* access modifiers changed from: private */
    @Nullable
    public final AdFormat zzb;
    /* access modifiers changed from: private */
    @Nullable
    public String zzc;

    public zzfkr(String str, @Nullable AdFormat adFormat) {
        this.zza = str;
        this.zzb = adFormat;
    }

    public final zzfkr zzb(String str) {
        this.zzc = str;
        return this;
    }
}
