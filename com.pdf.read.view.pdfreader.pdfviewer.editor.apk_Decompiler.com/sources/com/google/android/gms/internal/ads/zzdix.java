package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.zzbs;
import com.ironsource.e9;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzdix extends zzdiy {
    private final JSONObject zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final boolean zze;
    private final boolean zzf;
    private final String zzg;
    @Nullable
    private final JSONObject zzh;

    public zzdix(zzfca zzfca, JSONObject jSONObject) {
        super(zzfca);
        this.zzb = zzbs.zzh(jSONObject, "tracking_urls_and_actions", "active_view");
        boolean z = false;
        this.zzc = zzbs.zzl(false, jSONObject, "allow_pub_owned_ad_view");
        this.zzd = zzbs.zzl(false, jSONObject, e9.c, "allow_pub_rendering");
        this.zze = zzbs.zzl(false, jSONObject, "enable_omid");
        this.zzg = zzbs.zzb("", jSONObject, "watermark_overlay_png_base64");
        this.zzf = jSONObject.optJSONObject("overlay") != null ? true : z;
        this.zzh = jSONObject.optJSONObject("omid_settings");
    }

    public final zzfcz zza() {
        JSONObject jSONObject = this.zzh;
        return jSONObject != null ? new zzfcz(jSONObject) : this.zza.zzV;
    }

    public final String zzb() {
        return this.zzg;
    }

    @Nullable
    public final JSONObject zzc() {
        JSONObject jSONObject = this.zzb;
        if (jSONObject != null) {
            return jSONObject;
        }
        try {
            return new JSONObject(this.zza.zzz);
        } catch (JSONException unused) {
            return null;
        }
    }

    public final boolean zzd() {
        return this.zze;
    }

    public final boolean zze() {
        return this.zzc;
    }

    public final boolean zzf() {
        return this.zzd;
    }

    public final boolean zzg() {
        return this.zzf;
    }
}
