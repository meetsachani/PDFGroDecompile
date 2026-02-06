package com.google.android.gms.internal.ads;

import org.json.JSONObject;

final class zzcma implements zzclh {
    private final zzbyf zza;

    public zzcma(zzbyf zzbyf) {
        this.zza = zzbyf;
    }

    public final void zza(JSONObject jSONObject) {
        this.zza.zzb(jSONObject.optBoolean("npa_reset") ? -1 : jSONObject.optBoolean("npa"), jSONObject.optLong("timestamp"));
    }
}
