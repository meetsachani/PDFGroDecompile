package com.apm.insight.j;

import android.content.Context;
import android.os.Handler;
import com.apm.insight.e;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.o;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Map;

public final class b extends a {

    /* renamed from: b  reason: collision with root package name */
    private static Runnable f3194b = new Runnable() {
        public final void run() {
            m.a().a().removeCallbacks(this);
            m.a().a((Runnable) new b(m.a().a(), e.g()));
        }
    };
    private Context a;

    public b(Handler handler, Context context) {
        super(handler, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        this.a = context;
    }

    public static void c() {
        m.a().a(f3194b, 100);
    }

    public final void run() {
        Map<String, Object> map;
        try {
            map = e.a().c().getCommonParams();
        } catch (Throwable unused) {
            map = null;
        }
        if (map != null) {
            try {
                if (com.apm.insight.nativecrash.b.a(map)) {
                    a(b());
                    return;
                }
            } catch (Throwable unused2) {
                return;
            }
        }
        o.a().a(map, com.apm.insight.entity.b.b());
    }
}
