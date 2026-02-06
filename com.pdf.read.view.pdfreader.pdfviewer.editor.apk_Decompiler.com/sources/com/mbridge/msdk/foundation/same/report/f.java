package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.ironsource.dc;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.tracker.e;
import com.mbridge.msdk.tracker.m;
import java.net.URLEncoder;
import org.json.JSONObject;

public class f {

    /* renamed from: b  reason: collision with root package name */
    private static volatile f f5600b;
    private volatile m a;

    public static f a() {
        if (f5600b == null) {
            synchronized (f.class) {
                try {
                    if (f5600b == null) {
                        f5600b = new f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5600b;
    }

    public m b() {
        if (this.a == null) {
            this.a = d.b().d();
        }
        return this.a;
    }

    public void c() {
        b().a();
    }

    public void a(Context context, String str, String str2, String str3, String str4, int i) {
        m b2 = a().b();
        if (b2 != null) {
            if (!b2.a("2000105")) {
                o0.a("MetricsReportUtil", "reportClickImpException can not track");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (TextUtils.isEmpty(str2)) {
                    jSONObject.put("url", "");
                } else {
                    jSONObject.put("url", URLEncoder.encode(str2, dc.N));
                }
                jSONObject.put("type", i);
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject.put("rid", str3);
                }
                if (!TextUtils.isEmpty(str4)) {
                    jSONObject.put("rid_n", str4);
                }
                try {
                    long[] e = b2.e();
                    jSONObject.put("track_time", e[0]);
                    jSONObject.put("track_count", e[1]);
                    jSONObject.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, b2.d());
                } catch (Exception unused) {
                }
                jSONObject.put("reason", URLEncoder.encode(str, dc.N));
                e eVar = new e("2000105");
                eVar.a(jSONObject);
                eVar.a(0);
                eVar.b(0);
                eVar.a(c.d());
                b2.d(eVar);
            } catch (Exception e2) {
                o0.b("MetricsReportUtil", e2.getMessage());
            }
        }
    }
}
