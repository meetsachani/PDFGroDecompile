package com.google.android.gms.ads.nonagon.signalgeneration;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.internal.ads.zzdep;
import com.google.android.gms.internal.ads.zzdsd;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzw implements zzdep {
    private final zzdsd zza;
    private final zzv zzb;
    private final String zzc;
    private final int zzd;

    public zzw(zzdsd zzdsd, zzv zzv, String str, int i) {
        this.zza = zzdsd;
        this.zzb = zzv;
        this.zzc = str;
        this.zzd = i;
    }

    public final void zze(@Nullable zzbk zzbk) {
        String str;
        if (zzbk != null && this.zzd != 2) {
            if (!TextUtils.isEmpty(zzbk.zzc)) {
                try {
                    str = new JSONObject(zzbk.zzc).optString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID);
                } catch (JSONException e) {
                    zzv.zzp().zzw(e, "RenderSignals.getRequestId");
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    this.zzb.zze(str, zzbk.zzc, this.zza);
                    return;
                }
                return;
            }
            this.zzb.zze(this.zzc, zzbk.zzb, this.zza);
        }
    }

    public final void zzf(@Nullable String str) {
    }
}
