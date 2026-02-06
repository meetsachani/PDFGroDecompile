package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.c;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.setting.g;
import org.json.JSONObject;

public class k {
    public static void a(e eVar, Context context) {
    }

    public static JSONObject a(Context context, g gVar) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            String p = k0.p();
            if (!TextUtils.isEmpty(p)) {
                jSONObject.put("manufacturer", p);
            }
            int m = k0.m();
            if (m != -1) {
                jSONObject.put("sdkint", m);
            }
            String x = k0.x(context);
            if (!TextUtils.isEmpty(x)) {
                jSONObject.put("is24H", x);
            }
            String x2 = k0.x();
            if (!TextUtils.isEmpty(x2)) {
                jSONObject.put("totalram", x2);
            }
            String y = k0.y(context);
            if (!TextUtils.isEmpty(y)) {
                jSONObject.put("totalmemory", y);
            }
            jSONObject.put("adid_limit", f.a() + "");
            jSONObject.put("adid_limit_dev", b.j() ? "1" : "0");
        }
        if (gVar.s0() == 1 && !TextUtils.isEmpty(f.e()) && c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            jSONObject.put("az_aid_info", f.e());
        }
        return jSONObject;
    }
}
