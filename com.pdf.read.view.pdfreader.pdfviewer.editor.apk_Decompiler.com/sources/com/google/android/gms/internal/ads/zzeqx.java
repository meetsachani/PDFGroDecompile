package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

final class zzeqx implements zzeub {
    private final String zza;
    private final String zzb;
    @Nullable
    private final Bundle zzc;

    public /* synthetic */ zzeqx(String str, String str2, Bundle bundle, zzeqy zzeqy) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = bundle;
    }

    public final /* synthetic */ void zza(Object obj) {
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Bundle bundle = ((zzcva) obj).zza;
        bundle.putString("consent_string", this.zza);
        bundle.putString("fc_consent", this.zzb);
        Bundle bundle2 = this.zzc;
        if (bundle2 != null) {
            bundle.putBundle("iab_consent_info", bundle2);
        }
    }
}
