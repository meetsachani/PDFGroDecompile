package com.inmobi.media;

import android.os.Debug;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.y9  reason: case insensitive filesystem */
public abstract class C6090y9 {
    public static final CrashConfig a = ((CrashConfig) V4.a("crashReporting", "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig", (J2) null));

    static {
        LinkedHashMap linkedHashMap = K2.a;
        System.currentTimeMillis();
    }

    public static void a(JSONObject jSONObject, boolean z, boolean z2, long j) {
        int i;
        int i2;
        long[] jArr;
        C8255OooO0o0.OooOOO0(jSONObject, "payload");
        if (a.getCrashConfig().getReportOOMInfo() && z) {
            C5898l3 l3Var = z2 ? C5883k3.d : C5853i3.d;
            C8255OooO0o0.OooOOO0(l3Var, "type");
            C5796e6 a2 = C6100z5.a();
            if (a2 != null) {
                String str = l3Var.c;
                C8255OooO0o0.OooOOO0(str, "key");
                a2.a(l3Var.c, a2.a.getInt(str, 0) + 1, true);
            }
            C5796e6 a3 = C6100z5.a();
            if (a3 != null) {
                String str2 = l3Var.a;
                C8255OooO0o0.OooOOO0(str2, "key");
                long j2 = a3.a.getLong(str2, 0);
                String str3 = l3Var.f4525b;
                if (j2 == 0) {
                    a3.a(str3, j, true);
                } else {
                    a3.a(str3, j - j2, true);
                }
            }
            if (z2) {
                C5883k3 k3Var = C5883k3.d;
                C8255OooO0o0.OooOOO0(k3Var, "type");
                C5796e6 a4 = C6100z5.a();
                if (a4 != null) {
                    String str4 = k3Var.c;
                    C8255OooO0o0.OooOOO0(str4, "key");
                    i = a4.a.getInt(str4, 0);
                } else {
                    i = 0;
                }
                C5853i3 i3Var = C5853i3.d;
                C8255OooO0o0.OooOOO0(i3Var, "type");
                C5796e6 a5 = C6100z5.a();
                if (a5 != null) {
                    String str5 = i3Var.c;
                    C8255OooO0o0.OooOOO0(str5, "key");
                    i2 = a5.a.getInt(str5, 0);
                } else {
                    i2 = 0;
                }
                int i3 = i + i2;
                float f = i3 > 0 ? (((float) i) * 100.0f) / ((float) i3) : 0.0f;
                jSONObject.put("inmobiOOMCount", i);
                jSONObject.put("appOOMCount", i2);
                jSONObject.put("appOomCrashInterval", C6100z5.a(i3Var));
                jSONObject.put("inmOOMCrashInterval", C6100z5.a(k3Var));
                jSONObject.put("oomRatioInMobiToApp", Float.valueOf(f));
                if (!E3.a.H()) {
                    jArr = null;
                } else {
                    long j3 = 0;
                    long j4 = 0;
                    for (Map.Entry next : Debug.getRuntimeStats().entrySet()) {
                        String str6 = (String) next.getKey();
                        String str7 = (String) next.getValue();
                        if (C8255OooO0o0.OooO0o(str6, "art.gc.blocking-gc-count")) {
                            C8255OooO0o0.OooOO0(str7);
                            Long o0OOO0o = C8337OooOOo0.o0OOO0o(str7);
                            j3 = o0OOO0o != null ? o0OOO0o.longValue() : 0;
                        } else if (C8255OooO0o0.OooO0o(str6, "art.gc.gc-count")) {
                            C8255OooO0o0.OooOO0(str7);
                            Long o0OOO0o2 = C8337OooOOo0.o0OOO0o(str7);
                            j4 = o0OOO0o2 != null ? o0OOO0o2.longValue() : 0;
                        }
                    }
                    jArr = new long[]{j3, j4};
                }
                if (jArr != null) {
                    jSONObject.put("blockingGcCount", jArr[0]);
                    jSONObject.put("gcCount", jArr[1]);
                }
            }
        }
    }
}
