package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONException;
import org.json.JSONObject;

final class zzdtn {
    /* access modifiers changed from: private */
    @Nullable
    public Long zza;
    private final String zzb;
    /* access modifiers changed from: private */
    @Nullable
    public String zzc;
    /* access modifiers changed from: private */
    @Nullable
    public Integer zzd;
    /* access modifiers changed from: private */
    @Nullable
    public String zze;
    /* access modifiers changed from: private */
    @Nullable
    public Integer zzf;

    public /* synthetic */ zzdtn(String str, zzdto zzdto) {
        this.zzb = str;
    }

    public static /* bridge */ /* synthetic */ String zza(zzdtn zzdtn) {
        String str = (String) zzbd.zzc().zzb(zzbde.zzku);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(IronSourceConstants.EVENTS_OBJECT_ID, zzdtn.zza);
            jSONObject.put("eventCategory", zzdtn.zzb);
            jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, zzdtn.zzc);
            jSONObject.putOpt(IronSourceConstants.EVENTS_ERROR_CODE, zzdtn.zzd);
            jSONObject.putOpt("rewardType", zzdtn.zze);
            jSONObject.putOpt(IronSourceConstants.EVENTS_REWARD_AMOUNT, zzdtn.zzf);
        } catch (JSONException unused) {
            int i = zze.zza;
            zzo.zzj("Could not convert parameters to JSON.");
        }
        return C3038OoooO.OooO0o(str, "(\"h5adsEvent\",", jSONObject.toString(), ");");
    }
}
