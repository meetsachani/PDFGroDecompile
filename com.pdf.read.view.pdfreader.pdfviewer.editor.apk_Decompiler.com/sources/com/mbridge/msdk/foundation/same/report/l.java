package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.ironsource.dc;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.o0;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class l {
    private final Map<String, String> a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5603b;

    public static class b {
        /* access modifiers changed from: private */
        public final Map<String, String> a = new HashMap();
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final String f5604b;

        public b(String str) {
            this.f5604b = str;
        }

        public l a() {
            return new l(this);
        }
    }

    private void a(Map<String, String> map, JSONObject jSONObject) {
        if (map != null && !map.isEmpty() && jSONObject != null) {
            try {
                for (String next : map.keySet()) {
                    jSONObject.put(next, a(map.get(next)));
                }
            } catch (Exception e) {
                o0.b("SameCommonReporter", e.getMessage());
            }
        }
    }

    public void b(String str) {
        if (!TextUtils.isEmpty(this.f5603b)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", this.f5603b);
                a(this.a, jSONObject);
                d.b().a(jSONObject);
            } catch (Throwable th) {
                o0.b("SameCommonReporter", th.getMessage());
            }
        }
    }

    private l(b bVar) {
        this.f5603b = bVar.f5604b;
        this.a = bVar.a;
    }

    private String a(String str) {
        try {
            return URLEncoder.encode(str, dc.N);
        } catch (Exception unused) {
            return str;
        }
    }
}
