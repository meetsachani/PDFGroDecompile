package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;

public final /* synthetic */ class zzbcz implements zzfwh {
    public final /* synthetic */ SharedPreferences zza;

    public /* synthetic */ zzbcz(SharedPreferences sharedPreferences) {
        this.zza = sharedPreferences;
    }

    public final Object zza() {
        return this.zza.getString("flag_configuration", JsonUtils.EMPTY_JSON);
    }
}
