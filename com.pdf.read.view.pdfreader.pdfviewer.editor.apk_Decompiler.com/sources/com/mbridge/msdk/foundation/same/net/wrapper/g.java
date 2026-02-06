package com.mbridge.msdk.foundation.same.net.wrapper;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.c;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import org.json.JSONObject;

public class g {
    private static String a = "";

    /* renamed from: b  reason: collision with root package name */
    private static String f5587b = "";

    public static void a(e eVar) {
    }

    public static void b(e eVar) {
    }

    public static void c(e eVar) {
    }

    public static void a(e eVar, Context context) {
    }

    public static void a(e eVar, Context context, boolean z, com.mbridge.msdk.setting.g gVar) {
        if (eVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("dmt", k0.v() + "");
                    jSONObject.put("dmf", k0.h());
                    jSONObject.put("adid_limit", f.a() + "");
                    jSONObject.put("adid_limit_dev", b.j() ? "1" : "0");
                }
                if (gVar.s0() == 1 && !TextUtils.isEmpty(f.e()) && c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                    jSONObject.put("az_aid_info", f.e());
                }
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    if (!jSONObject.equals(f5587b)) {
                        a = i0.b(jSONObject.toString());
                    }
                    if (!TextUtils.isEmpty(a)) {
                        eVar.a("dvi", a);
                    }
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("CommonRequestParamsForAddDiff", e.getMessage());
                }
            }
        }
    }
}
