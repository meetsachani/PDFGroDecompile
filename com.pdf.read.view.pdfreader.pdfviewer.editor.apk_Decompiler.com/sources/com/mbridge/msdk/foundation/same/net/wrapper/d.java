package com.mbridge.msdk.foundation.same.net.wrapper;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.exception.a;
import com.mbridge.msdk.foundation.tools.o0;
import org.json.JSONObject;

public abstract class d extends c<JSONObject> {
    private static final String a = "d";

    private void a(e<JSONObject> eVar) {
        if (eVar.f5577b.d == 204) {
            a(new JSONObject());
        } else {
            b(eVar);
        }
    }

    private void b(e<JSONObject> eVar) {
        T t = eVar.c;
        if (t == null) {
            a("response result is null");
            return;
        }
        int optInt = ((JSONObject) t).optInt("status", -9999);
        if (optInt == -9999) {
            a((JSONObject) eVar.c);
        } else if (optInt == 1 || optInt == 200) {
            a(((JSONObject) eVar.c).optJSONObject("data"));
        } else {
            String optString = ((JSONObject) eVar.c).optString("msg");
            if (TextUtils.isEmpty(optString)) {
                optString = "error message is null";
            }
            a(optString);
        }
    }

    public abstract void a(String str);

    public abstract void a(JSONObject jSONObject);

    public void onError(a aVar) {
        String str = a;
        o0.b(str, "errorCode = " + aVar.a);
        a(com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    public void onSuccess(e<JSONObject> eVar) {
        if (eVar == null) {
            a("response is null");
            return;
        }
        super.onSuccess(eVar);
        if (eVar.f5577b == null) {
            b(eVar);
        } else {
            a(eVar);
        }
    }
}
