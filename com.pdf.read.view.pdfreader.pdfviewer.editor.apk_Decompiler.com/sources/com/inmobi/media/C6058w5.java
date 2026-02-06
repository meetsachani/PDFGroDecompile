package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.LinkedHashMap;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.w5  reason: case insensitive filesystem */
public final class C6058w5 implements J2 {
    public static final C6058w5 a;

    /* renamed from: b  reason: collision with root package name */
    public static final CrashConfig f4586b;
    public static final A3 c;
    public static final C5826g6 d;

    static {
        C6058w5 w5Var = new C6058w5();
        a = w5Var;
        LinkedHashMap linkedHashMap = K2.a;
        Config a2 = I2.a("crashReporting", Kb.b(), w5Var);
        C8255OooO0o0.OooOO0O(a2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig");
        CrashConfig crashConfig = (CrashConfig) a2;
        f4586b = crashConfig;
        long currentTimeMillis = System.currentTimeMillis();
        d = new C5826g6(crashConfig);
        Context d2 = Kb.d();
        if (d2 != null) {
            c = new A3(d2, crashConfig, Kb.f());
        }
        if (crashConfig.getCrashConfig().getReportSessionInfo()) {
            C5868j3 j3Var = C5868j3.d;
            C8255OooO0o0.OooOOO0(j3Var, "type");
            C5796e6 a3 = C6100z5.a();
            if (a3 != null) {
                a3.a(j3Var.a, currentTimeMillis, true);
            }
            C5796e6 a4 = C6100z5.a();
            if (a4 != null) {
                C5796e6.a(a4, "s-cnt", 0, false, 4, (Object) null);
            }
        }
        if (C6090y9.a.getCrashConfig().getReportOOMInfo()) {
            for (C5898l3 l3Var : OooOO0O.o00Ooo(C5883k3.d, C5853i3.d)) {
                C8255OooO0o0.OooOOO0(l3Var, "type");
                C5796e6 a5 = C6100z5.a();
                if (a5 != null) {
                    a5.a(l3Var.a, currentTimeMillis, true);
                }
            }
        }
    }

    public static void a(JSONObject jSONObject, boolean z, long j) {
        C8255OooO0o0.OooOOO0(jSONObject, "payload");
        if (f4586b.getCrashConfig().getReportSessionInfo() && z) {
            C5868j3 j3Var = C5868j3.d;
            C8255OooO0o0.OooOOO0(j3Var, "crashType");
            C5796e6 a2 = C6100z5.a();
            if (a2 != null) {
                String str = j3Var.a;
                C8255OooO0o0.OooOOO0(str, "key");
                long j2 = a2.a.getLong(str, 0);
                String str2 = j3Var.f4525b;
                if (j2 == 0) {
                    a2.a(str2, j, true);
                } else {
                    a2.a(str2, j - j2, true);
                }
            }
            jSONObject.put("crashFreeSessionLength", C6100z5.a(j3Var));
            C5796e6 a3 = C6100z5.a();
            int i = 0;
            if (a3 != null) {
                i = a3.a.getInt("s-cnt", 0);
            }
            jSONObject.put("crashFreeSessionCount", i);
        }
    }

    public final void a() {
        C5796e6 a2;
        if (f4586b.getCrashConfig().getReportSessionInfo() && (a2 = C6100z5.a()) != null) {
            C5796e6.a(a2, "s-cnt", a2.a.getInt("s-cnt", 0) + 1, false, 4, (Object) null);
        }
        A3 a3 = c;
        if (a3 != null) {
            for (C6098z3 a4 : a3.c) {
                a4.a();
            }
        }
        d.c();
    }

    public final void a(Config config) {
        C8255OooO0o0.OooOOO0(config, "config");
        if (config instanceof CrashConfig) {
            C5826g6 g6Var = d;
            CrashConfig crashConfig = (CrashConfig) config;
            g6Var.getClass();
            g6Var.a = crashConfig;
            C6086y5 y5Var = g6Var.c;
            y5Var.getClass();
            y5Var.a.a = crashConfig.getCrashConfig().getSamplingPercent();
            y5Var.f4593b.a = crashConfig.getCatchConfig().getSamplingPercent();
            y5Var.c.a = crashConfig.getANRConfig().getWatchdog().getSamplingPercent();
            y5Var.d.a = crashConfig.getANRConfig().getAppExitReason().getSamplingPercent();
            C5824g4 g4Var = g6Var.f4499b;
            if (g4Var != null) {
                C5779d4 eventConfig = crashConfig.getEventConfig();
                C8255OooO0o0.OooOOO0(eventConfig, "eventConfig");
                g4Var.i = eventConfig;
            }
            A3 a3 = c;
            if (a3 != null) {
                a3.a = crashConfig;
            }
        }
    }
}
