package com.google.android.gms.internal.ads;

import android.os.Bundle;
import org.json.JSONObject;

public final class zzepb implements zzeub {
    private final JSONObject zza;
    private final JSONObject zzb;

    public zzepb(JSONObject jSONObject, JSONObject jSONObject2) {
        this.zza = jSONObject;
        this.zzb = jSONObject2;
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        JSONObject jSONObject = this.zzb;
        zzcva zzcva = (zzcva) obj;
        if (jSONObject != null) {
            zzcva.zzb.putString("fwd_common_cld", jSONObject.toString());
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Bundle bundle = ((zzcva) obj).zza;
        JSONObject jSONObject = this.zza;
        if (jSONObject != null) {
            bundle.putString("fwd_cld", jSONObject.toString());
        }
        JSONObject jSONObject2 = this.zzb;
        if (jSONObject2 != null) {
            bundle.putString("fwd_common_cld", jSONObject2.toString());
        }
    }
}
