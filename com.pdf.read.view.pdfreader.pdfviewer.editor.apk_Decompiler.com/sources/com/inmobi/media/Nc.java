package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public abstract class Nc {
    public static final JSONObject a = new JSONObject();

    /* renamed from: b  reason: collision with root package name */
    public static final LinkedHashSet f4393b = new LinkedHashSet();
    public static Rc c;

    public static void a() {
        synchronized (a) {
            c = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static boolean b() {
        boolean z;
        synchronized (a) {
            Rc rc = c;
            z = rc != null && !rc.A.get();
        }
        return z;
    }

    public static void c() {
        Rc rc;
        synchronized (a) {
            try {
                if (b() && (rc = c) != null) {
                    rc.A.compareAndSet(false, true);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        d();
    }

    public static void d() {
        LinkedHashMap linkedHashMap = K2.a;
        SignalsConfig.UnifiedIdServiceConfig unifiedIdServiceConfig = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", (J2) null)).getUnifiedIdServiceConfig();
        synchronized (a) {
            String url = unifiedIdServiceConfig.getUrl();
            Config a2 = I2.a("signals", Kb.b(), (J2) null);
            C8255OooO0o0.OooOO0O(a2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
            Rc rc = new Rc(url, new Kc(((SignalsConfig) a2).getIncludeIdParams()), Kb.b(), unifiedIdServiceConfig.getMaxRetries(), unifiedIdServiceConfig.getRetryInterval(), unifiedIdServiceConfig.getTimeout());
            c = rc;
            C5900l5 l5Var = new C5900l5(new Oc(rc, f4393b), rc);
            HashMap hashMap = new HashMap();
            C5862ic icVar = C5862ic.a;
            C5862ic.b("UnifiedIdNetworkCallRequested", hashMap, C5922mc.SDK);
            ((ScheduledThreadPoolExecutor) C5914m4.f4532b.getValue()).submit(l5Var);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static void e() {
        synchronized (a) {
            try {
                Rc rc = c;
                if (rc != null) {
                    rc.A.compareAndSet(false, true);
                }
                c = null;
                f4393b.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
