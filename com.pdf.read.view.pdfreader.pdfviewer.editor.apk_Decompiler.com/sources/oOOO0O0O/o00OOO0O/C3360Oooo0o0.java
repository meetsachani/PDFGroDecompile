package oOOO0O0O.o00ooO0O;

import org.json.JSONObject;

/* renamed from: oOOO0O0O.o00ooO0O.Oooo0o0  reason: case insensitive filesystem */
public final class C3360Oooo0o0 {
    private final String zza;
    private final String zzb;

    public C3360Oooo0o0(JSONObject jSONObject) {
        this.zza = jSONObject.getString("rentalPeriod");
        String optString = jSONObject.optString("rentalExpirationPeriod");
        this.zzb = true == optString.isEmpty() ? null : optString;
    }
}
