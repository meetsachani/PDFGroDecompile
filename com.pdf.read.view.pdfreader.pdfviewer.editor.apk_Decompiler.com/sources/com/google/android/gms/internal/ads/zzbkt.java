package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;
import org.json.JSONObject;

final class zzbkt implements zzbku {
    final /* synthetic */ zzcak zza;

    public zzbkt(zzbkv zzbkv, zzcak zzcak) {
        this.zza = zzcak;
        Objects.requireNonNull(zzbkv);
    }

    public final void zza(@Nullable String str) {
        this.zza.zzd(new zzbol(str));
    }

    public final void zzb(JSONObject jSONObject) {
        this.zza.zzc(jSONObject);
    }
}
