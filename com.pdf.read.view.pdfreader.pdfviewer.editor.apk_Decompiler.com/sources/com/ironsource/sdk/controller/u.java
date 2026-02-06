package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.environment.StringUtils;
import com.ironsource.is;
import com.ironsource.iw;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q9;
import com.ironsource.ro;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.yk;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

public class u {
    private static final String d = "u";
    private static final String e = "updateToken";
    private static final String f = "getToken";
    private static final String g = "functionName";
    private static final String h = "functionParams";
    private static final String i = "success";
    private static final String j = "fail";
    private ro a = new ro();

    /* renamed from: b  reason: collision with root package name */
    private Context f5185b;
    private iw c = new iw();

    public static class b {
        String a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f5186b;
        String c;
        String d;

        private b() {
        }
    }

    public u(Context context) {
        this.f5185b = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.a = jSONObject.optString("functionName");
        bVar.f5186b = jSONObject.optJSONObject("functionParams");
        bVar.c = jSONObject.optString("success");
        bVar.d = jSONObject.optString("fail");
        return bVar;
    }

    private void a(b bVar, yk ykVar) {
        try {
            JSONObject a2 = this.c.a();
            Iterator<String> keys = a2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = a2.get(next);
                if (obj instanceof String) {
                    a2.put(next, StringUtils.encodeURI((String) obj));
                }
            }
            ykVar.a(true, bVar.c, a2);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            ykVar.a(false, bVar.d, e2.getMessage());
        }
    }

    public void a(String str, yk ykVar) throws Exception {
        b a2 = a(str);
        if (e.equals(a2.a)) {
            a(a2.f5186b, a2, ykVar);
        } else if (f.equals(a2.a)) {
            a(a2, ykVar);
        } else {
            String str2 = d;
            Logger.i(str2, "unhandled API request " + str);
        }
    }

    public void a(JSONObject jSONObject, b bVar, yk ykVar) {
        is isVar = new is();
        try {
            this.a.a(jSONObject);
            ykVar.a(true, bVar.c, isVar);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            String str = d;
            Logger.i(str, "updateToken exception " + e2.getMessage());
            ykVar.a(false, bVar.d, isVar);
        }
    }
}
