package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.appevents.UserDataStore;
import com.ironsource.ne;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.tracker.e;
import com.mbridge.msdk.tracker.f;
import com.mbridge.msdk.tracker.h;
import com.mbridge.msdk.tracker.n;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public class c {
    /* access modifiers changed from: private */
    public static final String a = "c";

    public class a implements h {
        public JSONObject a(e eVar) {
            String str = "";
            if (eVar == null) {
                return null;
            }
            JSONObject d = eVar.d();
            if (d == null) {
                d = new JSONObject();
            }
            try {
                d.put("key", eVar.b());
                Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
                int s = k0.s(d2);
                if (!d.has("network_type")) {
                    d.put("network_type", s);
                    d.put("network_str", k0.a(d2, s));
                }
                if (!d.has(UserDataStore.STATE)) {
                    d.put(UserDataStore.STATE, System.currentTimeMillis());
                }
                String optString = d.optString(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                if (!TextUtils.isEmpty(optString)) {
                    String str2 = com.mbridge.msdk.foundation.controller.a.r.get(optString);
                    if (str2 != null) {
                        str = str2;
                    }
                    d.put("u_stid", str);
                }
                if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.V) && !d.has(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                    d.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, com.mbridge.msdk.foundation.same.a.V);
                }
                if (!TextUtils.isEmpty(com.mbridge.msdk.foundation.same.a.g) && !d.has("c")) {
                    d.put("c", com.mbridge.msdk.foundation.same.a.g);
                }
            } catch (Exception e) {
                o0.b(c.a, e.getMessage());
            }
            return d;
        }
    }

    public static JSONObject b() {
        return a.a();
    }

    public static f c() {
        return new n();
    }

    public static h d() {
        return new a();
    }

    public static boolean a(String str) {
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(com.mbridge.msdk.setting.h.b());
        if (DxDJysLV5r == null) {
            return true;
        }
        return b.a(DxDJysLV5r, str);
    }

    public static void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.remove("model");
                jSONObject.remove("brand");
                jSONObject.remove("screen_size");
                jSONObject.remove("sub_ip");
                jSONObject.remove("network_type");
                jSONObject.remove("useragent");
                jSONObject.remove(ne.c0);
                jSONObject.remove("language");
                jSONObject.remove("network_str");
                jSONObject.remove("mnc");
                jSONObject.remove("mcc");
                jSONObject.remove("os_version");
                jSONObject.remove("gp_version");
                jSONObject.remove("country_code");
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
                jSONObject.remove(com.mbridge.msdk.foundation.same.net.wrapper.e.d);
                jSONObject.remove(com.mbridge.msdk.foundation.same.net.wrapper.e.e);
                jSONObject.remove("power_rate");
                jSONObject.remove("charging");
                jSONObject.remove("timezone");
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.remove(ne.T0);
                jSONObject.remove("gaid2");
                jSONObject.remove("oaid");
                jSONObject.remove("az_aid_info");
            }
        }
    }
}
