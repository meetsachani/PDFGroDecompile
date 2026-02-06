package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import oOOO0O0O.o0oo0OOO.C6518HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;

public abstract class B9 {
    public static final void a(AdConfig.OmidConfig omidConfig, int i, C5904l9 l9Var, int i2) {
        byte[] bArr;
        C8255OooO0o0.OooOOO0(omidConfig, "$omidConfig");
        C8255OooO0o0.OooOOO0(l9Var, "$mNetworkRequest");
        Context d = Kb.d();
        if (d != null) {
            if ((System.currentTimeMillis() / ((long) 1000)) - new U9(d, "omid_js_store").b() > omidConfig.getExpiry()) {
                int i3 = 0;
                while (i3 <= i) {
                    C5919m9 b2 = l9Var.b();
                    Context d2 = Kb.d();
                    if (b2.b()) {
                        i3++;
                        if (i3 <= i) {
                            try {
                                Thread.sleep(((long) i2) * 1000);
                            } catch (InterruptedException unused) {
                            }
                        } else {
                            return;
                        }
                    } else if (d2 != null) {
                        U9 u9 = new U9(d2, "omid_js_store");
                        Map map = b2.e;
                        String str = null;
                        List list = map != null ? (List) map.get("Content-Encoding") : null;
                        if (C8255OooO0o0.OooO0o(list != null ? (String) list.get(0) : null, "gzip")) {
                            boolean z = C5964p9.a;
                            byte[] bArr2 = b2.f4534b;
                            if (bArr2 == null || bArr2.length == 0) {
                                bArr = new byte[0];
                            } else {
                                bArr = new byte[bArr2.length];
                                C8255OooO0o0.OooOO0(bArr2);
                                System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
                            }
                            byte[] a = C5964p9.a(bArr);
                            if (a != null) {
                                try {
                                    str = new String(a, eyd3OXAZgV.HISPj7KHQ7);
                                } catch (UnsupportedEncodingException unused2) {
                                }
                            }
                        } else {
                            str = b2.a();
                        }
                        if (str != null) {
                            u9.b("omid_js_string", str);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public static void a(AdConfig.OmidConfig omidConfig) {
        C8255OooO0o0.OooOOO0(omidConfig, "omidConfig");
        String url = omidConfig.getUrl();
        int maxRetries = omidConfig.getMaxRetries();
        int retryInterval = omidConfig.getRetryInterval();
        if (url != null) {
            C5904l9 l9Var = new C5904l9(url, (C5810f5) null);
            l9Var.x = false;
            l9Var.t = false;
            l9Var.u = false;
            ((ScheduledThreadPoolExecutor) C5914m4.f4532b.getValue()).submit(new C6518HISPj7KHQ7(omidConfig, maxRetries, l9Var, retryInterval));
        }
    }
}
