package oOOO0O0O.o00ooO0O;

import android.text.TextUtils;
import com.facebook.appevents.internal.Constants;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONArray;
import org.json.JSONObject;

public final class OooOOO {
    private final String zza;
    private final JSONObject zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;
    private final String zzi;
    private final String zzj;
    private final String zzk;
    private final List zzl;
    private final List zzm;

    public OooOOO(String str) {
        this.zza = str;
        JSONObject jSONObject = new JSONObject(str);
        this.zzb = jSONObject;
        String optString = jSONObject.optString("productId");
        this.zzc = optString;
        String optString2 = jSONObject.optString("type");
        this.zzd = optString2;
        if (TextUtils.isEmpty(optString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        } else if (!TextUtils.isEmpty(optString2)) {
            this.zze = jSONObject.optString("title");
            this.zzf = jSONObject.optString("name");
            this.zzg = jSONObject.optString("description");
            this.zzi = jSONObject.optString("packageDisplayName");
            this.zzj = jSONObject.optString("iconUrl");
            this.zzh = jSONObject.optString("skuDetailsToken");
            this.zzk = jSONObject.optString("serializedDocid");
            JSONArray optJSONArray = jSONObject.optJSONArray(Constants.GP_IAP_SUBSCRIPTION_OFFER_DETAILS);
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    arrayList.add(new OooOOO0(optJSONArray.getJSONObject(i)));
                }
                this.zzl = arrayList;
            } else {
                this.zzl = (optString2.equals("subs") || optString2.equals("play_pass_subs")) ? new ArrayList() : null;
            }
            JSONObject optJSONObject = this.zzb.optJSONObject(Constants.GP_IAP_ONE_TIME_PURCHASE_OFFER_DETAILS);
            JSONArray optJSONArray2 = this.zzb.optJSONArray("oneTimePurchaseOfferDetailsList");
            ArrayList arrayList2 = new ArrayList();
            if (optJSONArray2 != null) {
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    arrayList2.add(new OooOO0(optJSONArray2.getJSONObject(i2)));
                }
                this.zzm = arrayList2;
            } else if (optJSONObject != null) {
                arrayList2.add(new OooOO0(optJSONObject));
                this.zzm = arrayList2;
            } else {
                this.zzm = null;
            }
        } else {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
    }

    public final String BsUTWEAMAI() {
        return this.zzd;
    }

    public final String DxDJysLV5r() {
        return this.zzc;
    }

    public final String HISPj7KHQ7() {
        return this.zzg;
    }

    public final String OooO00o() {
        return this.zzk;
    }

    public final String OyIbF7L6XB() {
        return this.zzh;
    }

    public final List R7N8DF4OVS() {
        return this.zzl;
    }

    public final String SJowARcXwM() {
        return this.zzb.optString("packageName");
    }

    public final String Wja3o2vx62() {
        return this.zzf;
    }

    public final String cWbN6pumKk() {
        return this.zze;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOOO)) {
            return false;
        }
        return TextUtils.equals(this.zza, ((OooOOO) obj).zza);
    }

    public final OooOO0 eyd3OXAZgV() {
        List list = this.zzm;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (OooOO0) this.zzm.get(0);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        List list = this.zzl;
        String obj = this.zzb.toString();
        String valueOf = String.valueOf(list);
        StringBuilder sb = new StringBuilder("ProductDetails{jsonString='");
        C0810OooO0o.OooOo00(sb, this.zza, "', parsedJson=", obj, ", productId='");
        sb.append(this.zzc);
        sb.append("', productType='");
        sb.append(this.zzd);
        sb.append("', title='");
        sb.append(this.zze);
        sb.append("', productDetailsToken='");
        return OooOOO0.OooO0Oo(sb, this.zzh, "', subscriptionOfferDetails=", valueOf, "}");
    }
}
