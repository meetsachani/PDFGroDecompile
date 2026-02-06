package com.b.a.a.a;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.facebook.appevents.internal.Constants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Date;
import oOOO0O0O.o00O.BsUTWEAMAI;
import org.json.JSONException;
import org.json.JSONObject;

public class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new BsUTWEAMAI(26);
    public final String o0000OO;
    public final String o0000OO0;
    public final d o0000OOO;

    /* JADX WARNING: type inference failed for: r0v2, types: [com.b.a.a.a.d, java.lang.Object] */
    public e(Parcel parcel) {
        String readString = parcel.readString();
        this.o0000OO0 = readString;
        this.o0000OO = parcel.readString();
        d dVar = null;
        try {
            JSONObject jSONObject = new JSONObject(readString);
            ? obj = new Object();
            obj.o0000OO0 = jSONObject.optString("orderId");
            obj.o0000OO = jSONObject.optString("packageName");
            obj.o0000OOO = jSONObject.optString("productId");
            long optLong = jSONObject.optLong(Constants.GP_IAP_PURCHASE_TIME, 0);
            obj.o0000OOo = optLong != 0 ? new Date(optLong) : null;
            obj.o0000Oo0 = f.values()[jSONObject.optInt("purchaseState", 1)];
            obj.o0000Oo = jSONObject.optString(SDKConstants.PARAM_DEVELOPER_PAYLOAD);
            obj.o0000OoO = jSONObject.getString("purchaseToken");
            obj.o0000o0 = jSONObject.optBoolean(Constants.GP_IAP_AUTORENEWING);
            dVar = obj;
        } catch (JSONException e) {
            Log.e("iabv3.purchaseInfo", "Failed to parse response data", e);
        }
        this.o0000OOO = dVar;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.o0000OO0.equals(eVar.o0000OO0) && this.o0000OO.equals(eVar.o0000OO)) {
            d dVar = this.o0000OOO;
            String str = dVar.o0000OoO;
            d dVar2 = eVar.o0000OOO;
            if (str.equals(dVar2.o0000OoO) && dVar.o0000OOo.equals(dVar2.o0000OOo)) {
                return true;
            }
        }
        return false;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
    }
}
