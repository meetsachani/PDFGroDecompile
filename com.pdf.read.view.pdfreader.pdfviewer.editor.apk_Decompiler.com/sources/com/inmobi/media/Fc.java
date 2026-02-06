package com.inmobi.media;

import android.util.Base64;
import com.facebook.C3557OooO0oo;
import com.facebook.appevents.Wja3o2vx62;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.b;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6570R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;

public abstract class Fc {
    public static String a(Map map, String str) {
        C5825g5 a = Ea.a("getToken", "AB", false);
        long currentTimeMillis = System.currentTimeMillis();
        if (map != null) {
            Lb.a((String) map.get("tp"));
            Lb.b((String) map.get("tp-v"));
        }
        a();
        if (!Kb.q()) {
            if (a != null) {
                a.b("com.inmobi.media.Fc", "InMobi SDK is not initialised. Cannot fetch a token.");
            }
            a(90, currentTimeMillis, a);
            return null;
        }
        LinkedHashMap linkedHashMap = K2.a;
        RootConfig rootConfig = (RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", (J2) null);
        if (rootConfig.isMonetizationDisabled()) {
            a(2012, currentTimeMillis, a);
            if (a != null) {
                a.b("com.inmobi.media.Fc", "Monetization disabled. cannot provide token");
            }
            return null;
        }
        AdConfig adConfig = (AdConfig) V4.a(b.JSON_KEY_ADS, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", (J2) null);
        Gc gc = new Gc(new Kc(adConfig.getIncludeIdParams()), a, rootConfig, adConfig);
        gc.C = map;
        gc.B = str;
        HashMap cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk(new Pair("h-user-agent", Kb.k()));
        HashMap hashMap = gc.k;
        if (hashMap != null) {
            hashMap.putAll(cWbN6pumKk);
        }
        gc.f();
        if (gc.d) {
            a(currentTimeMillis, a);
            if (a != null) {
                a.a("com.inmobi.media.Fc", "get signals success");
            }
            String c = gc.c();
            Charset charset = eyd3OXAZgV.HISPj7KHQ7;
            byte[] bytes = c.getBytes(charset);
            C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] encode = Base64.encode(bytes, 8);
            C8255OooO0o0.OooOO0o(encode, "encode(...)");
            return new String(encode, charset);
        }
        if (a != null) {
            a.b("com.inmobi.media.Fc", "get Signals failed - GDPR Compliance");
        }
        a(2141, currentTimeMillis, a);
        return null;
    }

    public static final void b() {
        HashMap cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk(new Pair("networkType", E3.q()), new Pair("plType", "AB"));
        C5862ic icVar = C5862ic.a;
        C5862ic.b("AdGetSignalsCalled", cWbN6pumKk, C5922mc.SDK);
    }

    public static void a(int i, long j, C5825g5 g5Var) {
        if (g5Var != null) {
            g5Var.c("com.inmobi.media.Fc", "submitAdGetSignalsFailed - errorCode - " + i + ", startTime - " + j);
        }
        Kb.a((Runnable) new C6570R7N8DF4OVS(j, i));
        if (g5Var != null) {
            g5Var.a();
        }
    }

    public static final void a(long j, int i) {
        HashMap cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk(new Pair("latency", Long.valueOf(System.currentTimeMillis() - j)), new Pair("networkType", E3.q()), new Pair(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i)), new Pair("plType", "AB"));
        C5862ic icVar = C5862ic.a;
        C5862ic.b("AdGetSignalsFailed", cWbN6pumKk, C5922mc.SDK);
    }

    public static void a(long j, C5825g5 g5Var) {
        if (g5Var != null) {
            g5Var.c("com.inmobi.media.Fc", "submitAdGetSignalsSucceeded - startTime - " + j);
        }
        Kb.a((Runnable) new C3557OooO0oo(j, 1));
        if (g5Var != null) {
            g5Var.a();
        }
    }

    public static final void a(long j) {
        HashMap cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk(new Pair("latency", Long.valueOf(System.currentTimeMillis() - j)), new Pair("networkType", E3.q()), new Pair("plType", "AB"));
        C5862ic icVar = C5862ic.a;
        C5862ic.b("AdGetSignalsSucceeded", cWbN6pumKk, C5922mc.SDK);
    }

    public static void a() {
        Kb.a((Runnable) new Wja3o2vx62(28));
    }
}
