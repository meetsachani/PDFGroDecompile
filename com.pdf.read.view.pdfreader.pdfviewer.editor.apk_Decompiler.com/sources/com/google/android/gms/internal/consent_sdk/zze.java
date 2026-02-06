package com.google.android.gms.internal.consent_sdk;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

public final class zze {
    private final Executor zza;

    public zze(Executor executor) {
        this.zza = executor;
    }

    public final Executor zza() {
        return this.zza;
    }

    public final void zzb(@Nullable String str, @Nullable String str2, zzd... zzdArr) {
        this.zza.execute(new zzc(str, str2, zzdArr));
    }
}
