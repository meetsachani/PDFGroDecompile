package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUserDataModel;
import com.inmobi.unifiedId.InMobiUserDataTypes;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.ne;
import java.util.HashMap;
import java.util.Objects;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class Rc extends C5994rb {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Rc(String str, Kc kc, String str2, int i, int i2, int i3) {
        super(str, kc, str2, i, i2);
        C8255OooO0o0.OooOOO0(str, "url");
        this.p = i3;
    }

    public final void f() {
        InMobiUserDataTypes inMobiUserDataTypes;
        InMobiUserDataTypes inMobiUserDataTypes2;
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        HashMap hashMap4;
        String str;
        HashMap hashMap5;
        super.f();
        String.valueOf(C6085y4.a);
        HashMap a = C5770ca.a();
        HashMap hashMap6 = this.k;
        if (hashMap6 != null) {
            hashMap6.put("mk-version", Lb.a());
            String str2 = C5761c1.a;
            if (str2 != null) {
                String str3 = (String) hashMap6.put("bundle-id", str2);
            }
            hashMap6.put(ne.c0, Kb.k());
            hashMap6.put("ts", String.valueOf(System.currentTimeMillis()));
        }
        String str4 = this.m;
        if (!(str4 == null || (hashMap5 = this.k) == null)) {
            String str5 = (String) hashMap5.put("account_id", str4);
        }
        Boolean c = Jc.a.c();
        HashMap hashMap7 = this.k;
        if (hashMap7 != null) {
            if (c == null || (str = c.toString()) == null) {
                str = "true";
            }
            String str6 = (String) hashMap7.put(ne.s, str);
        }
        String str7 = (String) a.get("u-age");
        if (!(str7 == null || (hashMap4 = this.k) == null)) {
            String str8 = (String) hashMap4.put(IronSourceSegment.AGE, str7);
        }
        InMobiUserDataModel inMobiUserDataModel = C6085y4.a;
        if (inMobiUserDataModel == null || (inMobiUserDataTypes = inMobiUserDataModel.getEmailId()) == null || (inMobiUserDataTypes.getMd5() == null && inMobiUserDataTypes.getSha1() == null && inMobiUserDataTypes.getSha256() == null)) {
            inMobiUserDataTypes = null;
        }
        if (!(inMobiUserDataTypes == null || (hashMap3 = this.k) == null)) {
            String str9 = (String) hashMap3.put("email", String.valueOf(new U5().a((Object) inMobiUserDataTypes)));
        }
        InMobiUserDataModel inMobiUserDataModel2 = C6085y4.a;
        if (inMobiUserDataModel2 == null || (inMobiUserDataTypes2 = inMobiUserDataModel2.getPhoneNumber()) == null || (inMobiUserDataTypes2.getMd5() == null && inMobiUserDataTypes2.getSha1() == null && inMobiUserDataTypes2.getSha256() == null)) {
            inMobiUserDataTypes2 = null;
        }
        if (!(inMobiUserDataTypes2 == null || (hashMap2 = this.k) == null)) {
            String str10 = (String) hashMap2.put("phone", String.valueOf(new U5().a((Object) inMobiUserDataTypes2)));
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject b2 = C6030u5.b();
        if (b2 != null) {
            try {
                if (b2.has("ufids")) {
                    JSONArray jSONArray2 = b2.getJSONArray("ufids");
                    int length = jSONArray2.length();
                    for (int i = 0; i < length; i++) {
                        String string = jSONArray2.getJSONObject(i).has("src") ? jSONArray2.getJSONObject(i).getString("src") : null;
                        String string2 = jSONArray2.getJSONObject(i).has("signature") ? jSONArray2.getJSONObject(i).getString("signature") : null;
                        boolean z = System.currentTimeMillis() > jSONArray2.getJSONObject(i).getLong("expiry");
                        if (!(string == null || string2 == null)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("src", string);
                            jSONObject.put("signature", string2);
                            jSONObject.put("expired", z);
                            jSONArray.put(jSONObject);
                        }
                    }
                }
            } catch (JSONException unused) {
                Objects.toString(b2);
            }
        }
        HashMap hashMap8 = this.k;
        if (hashMap8 != null) {
            String jSONArray3 = jSONArray.toString();
            C8255OooO0o0.OooOO0o(jSONArray3, "toString(...)");
            String str11 = (String) hashMap8.put("ufids", jSONArray3);
        }
        InMobiUserDataModel inMobiUserDataModel3 = C6085y4.a;
        HashMap<String, String> extras = inMobiUserDataModel3 != null ? inMobiUserDataModel3.getExtras() : null;
        if (extras != null && (hashMap = this.k) != null) {
            hashMap.putAll(extras);
        }
    }
}
