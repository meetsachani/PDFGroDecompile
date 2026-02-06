package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzcny implements zzhgr {
    private final zzhha zza;

    private zzcny(zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzcny zza(zzhha zzhha) {
        return new zzcny(zzhha);
    }

    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb() {
        try {
            return new JSONObject(((zzcrr) this.zza).zzc().zzz);
        } catch (JSONException unused) {
            return null;
        }
    }
}
