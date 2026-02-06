package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.d9;
import com.ironsource.is;
import com.ironsource.on;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.vf;
import com.ironsource.yk;
import org.json.JSONException;
import org.json.JSONObject;

public class i {
    private static final String c = "i";
    private static final String d = "getDeviceData";
    private static final String e = "deviceDataFunction";
    private static final String f = "deviceDataParams";
    private static final String g = "success";
    private static final String h = "fail";
    private Context a;

    /* renamed from: b  reason: collision with root package name */
    private final vf f5159b = on.U().f();

    public static class b {
        String a;

        /* renamed from: b  reason: collision with root package name */
        JSONObject f5160b;
        String c;
        String d;

        private b() {
        }
    }

    public i(Context context) {
        this.a = context;
    }

    private is a() {
        is isVar = new is();
        isVar.b(SDKUtils.encodeString(d9.i.i0), SDKUtils.encodeString(String.valueOf(this.f5159b.c())));
        isVar.b(SDKUtils.encodeString(d9.i.j0), SDKUtils.encodeString(String.valueOf(this.f5159b.h(this.a))));
        isVar.b(SDKUtils.encodeString(d9.i.k0), SDKUtils.encodeString(String.valueOf(this.f5159b.J(this.a))));
        isVar.b(SDKUtils.encodeString(d9.i.l0), SDKUtils.encodeString(String.valueOf(this.f5159b.l(this.a))));
        isVar.b(SDKUtils.encodeString(d9.i.m0), SDKUtils.encodeString(String.valueOf(this.f5159b.c(this.a))));
        isVar.b(SDKUtils.encodeString(d9.i.n0), SDKUtils.encodeString(String.valueOf(this.f5159b.d(this.a))));
        return isVar;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.a = jSONObject.optString(e);
        bVar.f5160b = jSONObject.optJSONObject(f);
        bVar.c = jSONObject.optString("success");
        bVar.d = jSONObject.optString("fail");
        return bVar;
    }

    public void a(String str, yk ykVar) throws Exception {
        b a2 = a(str);
        if (d.equals(a2.a)) {
            ykVar.a(true, a2.c, a());
            return;
        }
        String str2 = c;
        Logger.i(str2, "unhandled API request " + str);
    }
}
