package com.pgl.ssdk;

import android.content.Context;
import com.pgl.ssdk.ces.a;
import com.pgl.ssdk.ces.b;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public class p0 extends m0 {
    private Context n;
    private final int o;

    public p0(Context context, int i) {
        super(context);
        this.n = context;
        this.o = i;
    }

    public String a() {
        int i = this.o;
        if (i == 222) {
            return "/ssdk/v2/r?os=0&ver=7.3.0.0.overseas-rc.3&mode=1&app_ver=" + b0.h(this.n) + "&region=" + d0.a() + "&did=" + b.d() + "&aid=" + b.c();
        } else if (i != 301) {
            return null;
        } else {
            return "/ssdk/sd/token?os=android&app_id=" + b.c() + "&did=" + b.d() + "&app_ver=" + b0.h(this.n) + "&platform=android&ver=7.3.0.0.overseas-rc.3&mode=1";
        }
    }

    public void a(int i, byte[] bArr) {
        if (i == 200) {
            try {
                int i2 = this.o;
                if (i2 == 222) {
                    ((Integer) a.meta(Sdk$SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, (Context) null, bArr)).getClass();
                } else if (i2 == 301) {
                    Object a = f1.a(bArr);
                    u0.b("write token result = ".concat(String.valueOf(a)));
                    if ((a instanceof Integer) && ((Integer) a).intValue() == 0) {
                        u0.b("write token succ");
                        f1.a = 200;
                    } else if (a instanceof String) {
                        f1.c = (String) a;
                        f1.a = 200;
                    }
                }
            } catch (Throwable unused) {
            }
        } else {
            n0.b(this.n);
        }
    }
}
