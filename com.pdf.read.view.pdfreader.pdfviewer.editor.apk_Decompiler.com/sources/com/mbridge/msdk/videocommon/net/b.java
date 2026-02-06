package com.mbridge.msdk.videocommon.net;

import android.content.Context;
import android.os.Build;
import com.ironsource.d9;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.same.net.wrapper.c;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.out.MBConfiguration;

public class b extends c {
    public b(Context context) {
        super(context);
    }

    public void addExtraParams(String str, e eVar) {
        try {
            super.addExtraParams(str, eVar);
            eVar.a(ne.G, "1");
            eVar.a("os_version", Build.VERSION.RELEASE);
            eVar.a("package_name", k0.t(this.mContext));
            eVar.a("app_version_name", k0.B(this.mContext));
            eVar.a("app_version_code", k0.A(this.mContext) + "");
            eVar.a(d9.h.n, k0.F(this.mContext) + "");
            eVar.a("model", k0.n());
            eVar.a("brand", k0.s());
            int s = k0.s(this.mContext);
            eVar.a("network_type", s + "");
            eVar.a("network_str", k0.a(this.mContext, s) + "");
            eVar.a("language", k0.p(this.mContext));
            eVar.a("timezone", k0.w());
            eVar.a("useragent", k0.i());
            eVar.a("sdk_version", MBConfiguration.SDK_VERSION);
            eVar.a("screen_size", k0.n(this.mContext) + "x" + k0.m(this.mContext));
            if (com.mbridge.msdk.util.b.a()) {
                eVar.a(ne.T0, "");
                eVar.a("gp_version", t.d(this.mContext));
                eVar.a("is_clever", a.C);
            } else {
                eVar.a(ne.T0, f.d());
            }
            eVar.a("gaid2", f.c());
            com.mbridge.msdk.foundation.same.net.wrapper.f.h(eVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
