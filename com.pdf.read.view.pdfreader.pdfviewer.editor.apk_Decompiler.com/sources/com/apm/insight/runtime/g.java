package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.ICommonParams;
import com.apm.insight.e;
import com.apm.insight.nativecrash.b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class g {
    private String a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f3239b = -1;

    public static b a(Context context) {
        return new b(context, new ICommonParams() {
            public final Map<String, Object> getCommonParams() {
                return new HashMap();
            }

            public final String getDeviceId() {
                return null;
            }

            public final List<String> getPatchInfo() {
                return null;
            }

            public final Map<String, Integer> getPluginInfo() {
                return null;
            }

            public final String getSessionId() {
                return null;
            }

            public final long getUserId() {
                return 0;
            }
        });
    }

    public final boolean b() {
        return this.a != null;
    }

    public final void a(String str) {
        this.a = str;
        o.a().a(str);
    }

    public final String a() {
        if (!TextUtils.isEmpty(this.a) && !"0".equals(this.a)) {
            return this.a;
        }
        String d = e.a().d();
        this.a = d;
        if (!TextUtils.isEmpty(d) && !"0".equals(this.a)) {
            return this.a;
        }
        String b2 = o.a().b();
        this.a = b2;
        return b2;
    }
}
