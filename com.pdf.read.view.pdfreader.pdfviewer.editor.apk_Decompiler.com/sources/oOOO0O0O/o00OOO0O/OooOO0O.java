package oOOO0O0O.o00ooO0O;

import com.facebook.appevents.internal.Constants;
import org.json.JSONObject;

public final class OooOO0O {
    private final String zza;
    private final long zzb;
    private final String zzc;
    private final String zzd;
    private final int zze;
    private final int zzf;

    public OooOO0O(JSONObject jSONObject) {
        this.zzd = jSONObject.optString(Constants.GP_IAP_BILLING_PERIOD);
        this.zzc = jSONObject.optString(Constants.GP_IAP_PRICE_CURRENCY_CODE_V5V7);
        this.zza = jSONObject.optString("formattedPrice");
        this.zzb = jSONObject.optLong(Constants.GP_IAP_PRICE_AMOUNT_MICROS_V5V7);
        this.zzf = jSONObject.optInt(Constants.GP_IAP_RECURRENCE_MODE);
        this.zze = jSONObject.optInt("billingCycleCount");
    }

    public final String BsUTWEAMAI() {
        return this.zzc;
    }

    public final long DxDJysLV5r() {
        return this.zzb;
    }

    public final int HISPj7KHQ7() {
        return this.zze;
    }

    public final int R7N8DF4OVS() {
        return this.zzf;
    }

    public final String Wja3o2vx62() {
        return this.zzd;
    }

    public final String eyd3OXAZgV() {
        return this.zza;
    }
}
