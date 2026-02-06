package com.mbridge.msdk.foundation.same.net.wrapper;

import android.content.Context;
import android.text.TextUtils;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.ne;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class f {
    public static void a(e eVar, Context context) {
        if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            eVar.a("withGP", k0.C() + "");
            eVar.a("has_wx", k0.D(context) + "");
            eVar.a("integrated_wx", k0.D() + "");
            eVar.a("opensdk_ver", k0.B() + "");
            eVar.a("wx_api_ver", k0.e(com.mbridge.msdk.foundation.controller.c.m().i()) + "");
            eVar.a("mnc", k0.r(com.mbridge.msdk.foundation.controller.c.m().d()));
            eVar.a("mcc", k0.q(com.mbridge.msdk.foundation.controller.c.m().d()));
            String j = k0.j();
            if (!TextUtils.isEmpty(j)) {
                eVar.a("hardware", j);
            }
            String str = "1";
            if (c.m().d() == 1) {
                eVar.a("dnt", str);
            }
            String str2 = e.f;
            eVar.a(str2, c.m().c() + "");
            eVar.a("adid_limit", com.mbridge.msdk.foundation.tools.f.a() + "");
            if (!b.j()) {
                str = "0";
            }
            eVar.a("adid_limit_dev", str);
        }
        if (c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
            String str3 = e.d;
            eVar.a(str3, r0.c() + "");
            String str4 = e.e;
            eVar.a(str4, r0.a() + "");
            eVar.a(e.j, k0.u());
        }
        eVar.a("pkg_source", k0.a(k0.t(context), context));
        if (com.mbridge.msdk.foundation.controller.c.m().j() != null) {
            eVar.a("web_env", com.mbridge.msdk.foundation.controller.c.m().j().toString());
        }
        eVar.a("http_req", "2");
        g.a(eVar, context);
        g(eVar);
    }

    public static void b(e eVar) {
        eVar.a("api_version", a.d);
    }

    public static void c(e eVar) {
        String str = com.mbridge.msdk.util.c.f6043b;
        if (!TextUtils.isEmpty(str)) {
            eVar.a("cronet_env", str);
        }
    }

    public static void d(e eVar) {
        eVar.a("dyview_type", a.w);
    }

    public static void e(e eVar) {
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        if (DxDJysLV5r == null) {
            DxDJysLV5r = h.b().a();
        }
        if (DxDJysLV5r.D() == 1) {
            eVar.a(InMobiSdk.IM_GDPR_CONSENT_IAB, c.m().e() + "");
        } else if (DxDJysLV5r.E0()) {
            eVar.a(InMobiSdk.IM_GDPR_CONSENT_IAB, c.m().e() + "");
        }
        String f = c.m().f();
        if (!TextUtils.isEmpty(f)) {
            eVar.a("tc_string", f);
        }
    }

    public static void f(e eVar) {
        try {
            if (TextUtils.isEmpty(a.V)) {
                a.V = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
            }
            if (!TextUtils.isEmpty(a.V)) {
                eVar.a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, a.V);
            }
            if (TextUtils.isEmpty(a.g)) {
                a.g = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a(com.mbridge.msdk.foundation.controller.a.q);
            }
            if (!TextUtils.isEmpty(a.g)) {
                eVar.a(com.mbridge.msdk.foundation.controller.a.q, a.g);
            }
        } catch (Exception e) {
            o0.b("CommonRequestParamsForAdd", e.getMessage());
        }
    }

    public static void g(e eVar) {
        a(eVar, true);
        i(eVar);
        f(eVar);
        e(eVar);
        a(eVar);
        c(eVar);
        g.a(eVar);
    }

    public static void h(e eVar) {
        if (c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            eVar.a("withGP", k0.C() + "");
            eVar.a("has_wx", k0.D(com.mbridge.msdk.foundation.controller.c.m().d()) + "");
            eVar.a("integrated_wx", k0.D() + "");
            eVar.a("opensdk_ver", k0.B() + "");
            eVar.a("wx_api_ver", k0.e(com.mbridge.msdk.foundation.controller.c.m().i()) + "");
            eVar.a("mnc", k0.r(com.mbridge.msdk.foundation.controller.c.m().d()));
            eVar.a("mcc", k0.q(com.mbridge.msdk.foundation.controller.c.m().d()));
            String j = k0.j();
            if (!TextUtils.isEmpty(j)) {
                eVar.a("hardware", j);
            }
            eVar.a("adid_limit", com.mbridge.msdk.foundation.tools.f.a() + "");
            eVar.a("adid_limit_dev", b.j() ? "1" : "0");
        }
        if (c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
            eVar.a(e.j, k0.u());
        }
        g.b(eVar);
        a(eVar, false);
        i(eVar);
        f(eVar);
        a(eVar);
        c(eVar);
    }

    public static void i(e eVar) {
        int A = k0.A();
        if (A != -1) {
            eVar.a("unknown_source", A + "");
        }
    }

    public static void j(e eVar) {
        if (k0.y() != 0) {
            eVar.a("tun", k0.y() + "");
        }
    }

    public static void k(e eVar) {
        if (eVar != null) {
            if (!c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                eVar.a("model");
                eVar.a("brand");
                eVar.a("screen_size");
                eVar.a("sub_ip");
                eVar.a("network_type");
                eVar.a("useragent");
                eVar.a(ne.c0);
                eVar.a("language");
                eVar.a("network_str");
                eVar.a("os_version");
                eVar.a("country_code");
                eVar.a("cronet_env");
                eVar.a("adid_limit");
                eVar.a("adid_limit_dev");
            }
            if (!c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
                eVar.a(e.d);
                eVar.a(e.e);
                eVar.a("power_rate");
                eVar.a("charging");
                eVar.a("timezone");
            }
            if (!c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                eVar.a(ne.T0);
                eVar.a("gaid2");
                eVar.a("az_aid_info");
            }
            g.c(eVar);
        }
    }

    public static void a(e eVar, boolean z) {
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        Context d = com.mbridge.msdk.foundation.controller.c.m().d();
        if (DxDJysLV5r != null) {
            if (!TextUtils.isEmpty(DxDJysLV5r.a()) && z) {
                eVar.a("a_stid", DxDJysLV5r.a());
            }
            try {
                g.a(eVar, d, z, DxDJysLV5r);
            } catch (Exception e) {
                o0.b("CommonRequestParamsForAdd", e.getMessage());
            }
        }
    }

    public static void a(e eVar) {
        String b2 = com.mbridge.msdk.foundation.tools.f.b();
        if (!TextUtils.isEmpty(b2)) {
            eVar.a("az_aid_info", b2);
        }
    }
}
