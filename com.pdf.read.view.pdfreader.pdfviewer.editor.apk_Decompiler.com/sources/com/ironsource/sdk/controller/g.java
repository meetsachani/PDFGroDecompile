package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q9;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

final class g {
    private static final String c = "com.ironsource.sdk.controller.g";
    private static final String d = "functionName";
    private static final String e = "params";
    private static final String f = "hash";
    private final b a;

    /* renamed from: b  reason: collision with root package name */
    private final s f5157b;

    public g(b bVar, s sVar) {
        this.a = bVar;
        this.f5157b = sVar;
    }

    private String a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("functionName", SDKUtils.encodeString(str));
            jSONObject.put("params", SDKUtils.encodeString(str2));
            jSONObject.put(f, SDKUtils.encodeString(str3));
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
        return jSONObject.toString();
    }

    private void b(String str, String str2, String str3) {
        this.a.a(a(str, str2, str3));
    }

    @JavascriptInterface
    public void messageHandler(String str, String str2, String str3) {
        try {
            String str4 = c;
            Logger.i(str4, "messageHandler(" + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str3 + ")");
            if (this.f5157b.a(str, str2, str3)) {
                a(str, str2);
            } else {
                b(str, str2, str3);
            }
        } catch (Exception e2) {
            a(e2);
        }
    }

    private void a(Exception exc) {
        if (exc instanceof NoSuchMethodException) {
            IronLog.INTERNAL.error(exc.toString());
            String str = c;
            Logger.i(str, "messageHandler failed with exception " + exc.getMessage());
            return;
        }
        a(exc.getLocalizedMessage());
    }

    private void a(String str) {
        this.a.b(str);
    }

    private void a(String str, String str2) throws Exception {
        this.a.a(str, str2);
    }
}
