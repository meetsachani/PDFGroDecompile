package com.google.android.gms.internal.ads;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import oOOO0O0O.oO0OooOO.C8027R7N8DF4OVS;

public final class zzcoa {
    private final zzdsj zza;
    private final zzfcn zzb;

    public zzcoa(zzdsj zzdsj, zzfcn zzfcn) {
        this.zza = zzdsj;
        this.zzb = zzfcn;
    }

    public final void zza(long j, int i) {
        zzdsi zza2 = this.zza.zza();
        zza2.zzd(this.zzb.zzb.zzb);
        zza2.zzb("action", "ad_closed");
        zza2.zzb("show_time", String.valueOf(j));
        zza2.zzb(FirebaseAnalytics.Param.AD_FORMAT, "app_open_ad");
        int i2 = i - 1;
        zza2.zzb("acr", i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "u" : CampaignEx.KEY_ACTIVITY_PATH_AND_NAME : C8027R7N8DF4OVS.o0000OOo : "cc" : "bb" : "h");
        zza2.zzj();
    }
}
