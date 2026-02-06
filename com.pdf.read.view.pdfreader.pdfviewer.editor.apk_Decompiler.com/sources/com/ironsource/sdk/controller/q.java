package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.b4;
import com.ironsource.is;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q9;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.yk;
import org.json.JSONException;
import org.json.JSONObject;

public class q {

    /* renamed from: b  reason: collision with root package name */
    private static final String f5181b = "q";
    private static final String c = "getPermissions";
    private static final String d = "isPermissionGranted";
    private static final String e = "permissions";
    private static final String f = "permission";
    private static final String g = "status";
    private static final String h = "functionName";
    private static final String i = "functionParams";
    private static final String j = "success";
    private static final String k = "fail";
    private static final String l = "unhandledPermission";
    private Context a;

    public static class b {
        String a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f5182b;
        String c;
        String d;

        private b() {
        }
    }

    public q(Context context) {
        this.a = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.a = jSONObject.optString("functionName");
        bVar.f5182b = jSONObject.optJSONObject("functionParams");
        bVar.c = jSONObject.optString("success");
        bVar.d = jSONObject.optString("fail");
        return bVar;
    }

    public void b(JSONObject jSONObject, b bVar, yk ykVar) {
        String str;
        boolean z;
        is isVar = new is();
        try {
            String string = jSONObject.getString(f);
            isVar.b(f, string);
            if (b4.d(this.a, string)) {
                isVar.b("status", String.valueOf(b4.c(this.a, string)));
                str = bVar.c;
                z = true;
            } else {
                isVar.b("status", l);
                str = bVar.d;
                z = false;
            }
            ykVar.a(z, str, isVar);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            isVar.b("errMsg", e2.getMessage());
            ykVar.a(false, bVar.d, isVar);
        }
    }

    public void a(String str, yk ykVar) throws Exception {
        b a2 = a(str);
        if (c.equals(a2.a)) {
            a(a2.f5182b, a2, ykVar);
        } else if (d.equals(a2.a)) {
            b(a2.f5182b, a2, ykVar);
        } else {
            String str2 = f5181b;
            Logger.i(str2, "PermissionsJSAdapter unhandled API request " + str);
        }
    }

    public void a(JSONObject jSONObject, b bVar, yk ykVar) {
        is isVar = new is();
        try {
            isVar.a("permissions", b4.a(this.a, jSONObject.getJSONArray("permissions")));
            ykVar.a(true, bVar.c, isVar);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            String str = f5181b;
            Logger.i(str, "PermissionsJSAdapter getPermissions JSON Exception when getting permissions parameter " + e2.getMessage());
            isVar.b("errMsg", e2.getMessage());
            ykVar.a(false, bVar.d, isVar);
        }
    }
}
