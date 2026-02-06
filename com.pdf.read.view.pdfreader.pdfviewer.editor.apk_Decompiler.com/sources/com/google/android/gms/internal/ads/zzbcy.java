package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;

public final /* synthetic */ class zzbcy implements zzfwh {
    public final /* synthetic */ SharedPreferences zza;

    public /* synthetic */ zzbcy(SharedPreferences sharedPreferences) {
        this.zza = sharedPreferences;
    }

    public final Object zza() {
        return this.zza.getString("app_settings_json", JsonUtils.EMPTY_JSON);
    }
}
