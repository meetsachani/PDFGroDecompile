package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzb;
import org.json.JSONObject;

public final class zzdhp {
    private final JSONObject zza;
    private final zzdny zzb;
    @Nullable
    private final zzb zzc;
    @Nullable
    private final zzbya zzd;

    public zzdhp(JSONObject jSONObject, zzdny zzdny, @Nullable zzb zzb2, @Nullable zzbya zzbya) {
        this.zza = jSONObject;
        this.zzb = zzdny;
        this.zzc = zzb2;
        this.zzd = zzbya;
    }

    @Nullable
    public final zzb zza() {
        return this.zzc;
    }

    @Nullable
    public final zzbya zzb() {
        return this.zzd;
    }

    public final zzdny zzc() {
        return this.zzb;
    }

    public final JSONObject zzd() {
        return this.zza;
    }
}
