package com.applovin.impl;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.facebook.internal.NativeProtocol;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class q0 {
    protected final k a;

    /* renamed from: b  reason: collision with root package name */
    protected final JSONObject f3440b;

    public enum a {
        NONE(0),
        IS_AL_GDPR(1000),
        IS_ELIGIBLE_FOR_TERMS_AND_PRIVACY_POLICY_ALERT(1001),
        HAS_TERMS_OF_SERVICE_URI(1002);
        
        private final int a;

        private a(int i) {
            this.a = i;
        }

        public int b() {
            return this.a;
        }
    }

    public enum b {
        ALERT,
        POST_ALERT,
        EVENT,
        REINIT,
        CMP_LOAD,
        CMP_SHOW,
        DECISION
    }

    public q0(JSONObject jSONObject, k kVar) {
        this.a = kVar;
        this.f3440b = jSONObject;
    }

    public static q0 a(JSONObject jSONObject, k kVar) {
        b c = c(JsonUtils.getString(jSONObject, "type", (String) null));
        if (c == b.ALERT) {
            return new r0(jSONObject, kVar);
        }
        if (c == b.EVENT) {
            return new t0(jSONObject, kVar);
        }
        return new q0(jSONObject, kVar);
    }

    public int b() {
        return JsonUtils.getInt(this.f3440b, "id", -1);
    }

    public b c() {
        return c(JsonUtils.getString(this.f3440b, "type", (String) null));
    }

    public String toString() {
        return "ConsentFlowState{id=" + b() + ", type=" + c() + "}";
    }

    private static b c(String str) {
        if ("alert".equalsIgnoreCase(str)) {
            return b.ALERT;
        }
        if ("post_alert".equalsIgnoreCase(str)) {
            return b.POST_ALERT;
        }
        if (NotificationCompat.CATEGORY_EVENT.equalsIgnoreCase(str)) {
            return b.EVENT;
        }
        if ("cmp_load".equalsIgnoreCase(str)) {
            return b.CMP_LOAD;
        }
        if ("cmp_show".equalsIgnoreCase(str)) {
            return b.CMP_SHOW;
        }
        if ("decision".equalsIgnoreCase(str)) {
            return b.DECISION;
        }
        if ("reinit".equalsIgnoreCase(str)) {
            return b.REINIT;
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o("Invalid type provided: ", str));
    }

    public String b(String str) {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f3440b, str, (JSONObject) null);
        JSONArray OooO = C3038OoooO.OooO(jSONObject, "replacements");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < OooO.length(); i++) {
            String obj = JsonUtils.getObjectAtIndex(OooO, i, "").toString();
            if ("<APP_NAME>".equalsIgnoreCase(obj)) {
                String str2 = (String) this.a.B().K().get(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING);
                if (StringUtils.isValidString(str2)) {
                    arrayList.add(str2);
                } else {
                    arrayList.add(k.a("THIS_APP"));
                }
            } else {
                arrayList.add(obj);
            }
        }
        return k.a(JsonUtils.getString(jSONObject, "key", (String) null), (List) arrayList);
    }

    public a a() {
        return a(JsonUtils.getString(this.f3440b, "decision_type", (String) null));
    }

    public int a(Boolean bool) {
        int i = JsonUtils.getInt(this.f3440b, "destination_state_id", -1);
        if (i > 0) {
            return i;
        }
        if (bool == null) {
            throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Decision needed for state: "));
        } else if (bool.booleanValue()) {
            return JsonUtils.getInt(this.f3440b, "destination_state_id_true", -1);
        } else {
            return JsonUtils.getInt(this.f3440b, "destination_state_id_false", -1);
        }
    }

    private static a a(String str) {
        if ("is_al_gdpr".equalsIgnoreCase(str)) {
            return a.IS_AL_GDPR;
        }
        if ("is_eligible_for_terms_and_privacy_policy_alert".equalsIgnoreCase(str)) {
            return a.IS_ELIGIBLE_FOR_TERMS_AND_PRIVACY_POLICY_ALERT;
        }
        if ("has_terms_of_service_uri".equalsIgnoreCase(str)) {
            return a.HAS_TERMS_OF_SERVICE_URI;
        }
        return a.NONE;
    }
}
