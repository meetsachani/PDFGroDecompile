package oOOO0O0O.o00ooO0O;

import com.facebook.appevents.internal.Constants;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.o00ooO0O.Oooo0oO  reason: case insensitive filesystem */
public final class C3361Oooo0oO {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final OooOO0O zzf;

    public C3361Oooo0oO(JSONObject jSONObject) {
        this.zza = jSONObject.getString("productId");
        this.zzb = jSONObject.optString("title");
        this.zzc = jSONObject.optString("name");
        this.zzd = jSONObject.optString("description");
        this.zze = jSONObject.optString(Constants.GP_IAP_BASE_PLAN_ID);
        JSONObject optJSONObject = jSONObject.optJSONObject("pricingPhase");
        this.zzf = optJSONObject == null ? null : new OooOO0O(optJSONObject);
    }
}
