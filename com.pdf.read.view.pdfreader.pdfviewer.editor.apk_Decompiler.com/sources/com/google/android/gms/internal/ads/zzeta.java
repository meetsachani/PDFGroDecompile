package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;

public final class zzeta implements zzeub {
    private final String zza;
    private final int zzb;

    public zzeta(String str, int i) {
        this.zza = str;
        this.zzb = i;
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        ((zzcva) obj).zzb.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.zza);
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Bundle bundle = ((zzcva) obj).zza;
        bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.zza);
        if (this.zzb == 2) {
            bundle.putInt("sod", 1);
        }
    }
}
