package oOOO0O0O.o00ooO0O;

import com.facebook.appevents.internal.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public final class OooOOO0 {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final C3339OooOO0o zzd;
    private final List zze;
    private final C3330OooO zzf;
    private final C3361Oooo0oO zzg;

    public OooOOO0(JSONObject jSONObject) {
        this.zza = jSONObject.optString(Constants.GP_IAP_BASE_PLAN_ID);
        String optString = jSONObject.optString(Constants.GP_IAP_OFFER_ID);
        C3361Oooo0oO oooo0oO = null;
        this.zzb = true == optString.isEmpty() ? null : optString;
        this.zzc = jSONObject.getString("offerIdToken");
        this.zzd = new C3339OooOO0o(jSONObject.getJSONArray(Constants.GP_IAP_SUBSCRIPTION_PRICING_PHASES));
        JSONObject optJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
        this.zzf = optJSONObject == null ? null : new C3330OooO(optJSONObject);
        JSONObject optJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
        this.zzg = optJSONObject2 != null ? new C3361Oooo0oO(optJSONObject2) : oooo0oO;
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(optJSONArray.getString(i));
            }
        }
        this.zze = arrayList;
    }

    public final C3339OooOO0o BsUTWEAMAI() {
        return this.zzd;
    }

    public final String DxDJysLV5r() {
        return this.zzc;
    }

    public final String HISPj7KHQ7() {
        return this.zza;
    }

    public final String Wja3o2vx62() {
        return this.zzb;
    }

    public final List eyd3OXAZgV() {
        return this.zze;
    }
}
