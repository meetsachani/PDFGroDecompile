package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.commons.core.configs.RootConfig;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.mbridge.msdk.foundation.entity.b;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class C2 {
    public static Config a(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "configType");
        switch (str.hashCode()) {
            case -60641721:
                if (str.equals("crashReporting")) {
                    return new CrashConfig(str2);
                }
                break;
            case 96432:
                if (str.equals(b.JSON_KEY_ADS)) {
                    return new AdConfig(str2);
                }
                break;
            case 3506402:
                if (str.equals("root")) {
                    return new RootConfig(str2);
                }
                break;
            case 780346297:
                if (str.equals("telemetry")) {
                    return new TelemetryConfig(str2);
                }
                break;
            case 2088265419:
                if (str.equals("signals")) {
                    return new SignalsConfig(str2);
                }
                break;
        }
        return new AdConfig(str2);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.inmobi.commons.core.configs.Config a(java.lang.String r6, org.json.JSONObject r7, java.lang.String r8, long r9) {
        /*
            java.lang.String r0 = "configType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.lang.String r0 = "jsonObject"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            int r0 = r6.hashCode()
            java.lang.Class<com.inmobi.commons.core.configs.AdConfig> r1 = com.inmobi.commons.core.configs.AdConfig.class
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            switch(r0) {
                case -60641721: goto L_0x00c8;
                case 96432: goto L_0x00af;
                case 3506402: goto L_0x0067;
                case 780346297: goto L_0x0034;
                case 2088265419: goto L_0x0017;
                default: goto L_0x0015;
            }
        L_0x0015:
            goto L_0x00d0
        L_0x0017:
            java.lang.String r0 = "signals"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0021
            goto L_0x00d0
        L_0x0021:
            com.inmobi.commons.core.configs.f r6 = com.inmobi.commons.core.configs.SignalsConfig.Companion
            r6.getClass()
            com.inmobi.media.U5 r6 = com.inmobi.commons.core.configs.f.a()
            java.lang.Class<com.inmobi.commons.core.configs.SignalsConfig> r0 = com.inmobi.commons.core.configs.SignalsConfig.class
            java.lang.Object r6 = r6.a((org.json.JSONObject) r7, (java.lang.Class<java.lang.Object>) r0)
            com.inmobi.commons.core.configs.Config r6 = (com.inmobi.commons.core.configs.Config) r6
            goto L_0x00f2
        L_0x0034:
            java.lang.String r0 = "telemetry"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x003e
            goto L_0x00d0
        L_0x003e:
            com.inmobi.media.kc r6 = com.inmobi.commons.core.configs.TelemetryConfig.Companion
            r6.getClass()
            com.inmobi.media.U5 r6 = new com.inmobi.media.U5
            r6.<init>()
            com.inmobi.media.ub r0 = new com.inmobi.media.ub
            java.lang.String r1 = "priorityEvents"
            java.lang.Class<com.inmobi.commons.core.configs.TelemetryConfig> r3 = com.inmobi.commons.core.configs.TelemetryConfig.class
            r0.<init>(r1, r3)
            com.inmobi.media.v6 r1 = new com.inmobi.media.v6
            com.inmobi.media.jc r4 = new com.inmobi.media.jc
            r4.<init>()
            r1.<init>(r4, r2)
            com.inmobi.media.U5 r6 = r6.a((com.inmobi.media.C6036ub) r0, (com.inmobi.media.C6022tb) r1)
            java.lang.Object r6 = r6.a((org.json.JSONObject) r7, (java.lang.Class<java.lang.Object>) r3)
            com.inmobi.commons.core.configs.Config r6 = (com.inmobi.commons.core.configs.Config) r6
            goto L_0x00f2
        L_0x0067:
            java.lang.String r0 = "root"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0070
            goto L_0x00d0
        L_0x0070:
            com.inmobi.commons.core.configs.e r6 = com.inmobi.commons.core.configs.RootConfig.Companion
            r6.getClass()
            com.inmobi.media.U5 r6 = new com.inmobi.media.U5
            r6.<init>()
            com.inmobi.media.ub r0 = new com.inmobi.media.ub
            java.lang.String r1 = "components"
            java.lang.Class<com.inmobi.commons.core.configs.RootConfig> r3 = com.inmobi.commons.core.configs.RootConfig.class
            r0.<init>(r1, r3)
            com.inmobi.media.v6 r1 = new com.inmobi.media.v6
            com.inmobi.commons.core.configs.d r4 = new com.inmobi.commons.core.configs.d
            r4.<init>()
            java.lang.Class<com.inmobi.commons.core.configs.RootConfig$ComponentConfig> r5 = com.inmobi.commons.core.configs.RootConfig.ComponentConfig.class
            r1.<init>(r4, r5)
            com.inmobi.media.U5 r6 = r6.a((com.inmobi.media.C6036ub) r0, (com.inmobi.media.C6022tb) r1)
            com.inmobi.media.ub r0 = new com.inmobi.media.ub
            java.lang.String r1 = "ipAddrTPSupport"
            r0.<init>(r1, r3)
            com.inmobi.media.v6 r1 = new com.inmobi.media.v6
            com.inmobi.media.sb r4 = new com.inmobi.media.sb
            r4.<init>()
            r1.<init>(r4, r2)
            com.inmobi.media.U5 r6 = r6.a((com.inmobi.media.C6036ub) r0, (com.inmobi.media.C6022tb) r1)
            java.lang.Object r6 = r6.a((org.json.JSONObject) r7, (java.lang.Class<java.lang.Object>) r3)
            com.inmobi.commons.core.configs.Config r6 = (com.inmobi.commons.core.configs.Config) r6
            goto L_0x00f2
        L_0x00af:
            java.lang.String r0 = "ads"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x00b8
            goto L_0x00d0
        L_0x00b8:
            com.inmobi.commons.core.configs.b r6 = com.inmobi.commons.core.configs.AdConfig.Companion
            r6.getClass()
            com.inmobi.media.U5 r6 = com.inmobi.commons.core.configs.b.a()
            java.lang.Object r6 = r6.a((org.json.JSONObject) r7, (java.lang.Class<java.lang.Object>) r1)
            com.inmobi.commons.core.configs.Config r6 = (com.inmobi.commons.core.configs.Config) r6
            goto L_0x00f2
        L_0x00c8:
            java.lang.String r0 = "crashReporting"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x00e0
        L_0x00d0:
            com.inmobi.commons.core.configs.b r6 = com.inmobi.commons.core.configs.AdConfig.Companion
            r6.getClass()
            com.inmobi.media.U5 r6 = com.inmobi.commons.core.configs.b.a()
            java.lang.Object r6 = r6.a((org.json.JSONObject) r7, (java.lang.Class<java.lang.Object>) r1)
            com.inmobi.commons.core.configs.Config r6 = (com.inmobi.commons.core.configs.Config) r6
            goto L_0x00f2
        L_0x00e0:
            com.inmobi.media.f3 r6 = com.inmobi.commons.core.configs.CrashConfig.Companion
            r6.getClass()
            com.inmobi.media.U5 r6 = new com.inmobi.media.U5
            r6.<init>()
            java.lang.Class<com.inmobi.commons.core.configs.CrashConfig> r0 = com.inmobi.commons.core.configs.CrashConfig.class
            java.lang.Object r6 = r6.a((org.json.JSONObject) r7, (java.lang.Class<java.lang.Object>) r0)
            com.inmobi.commons.core.configs.Config r6 = (com.inmobi.commons.core.configs.Config) r6
        L_0x00f2:
            if (r6 == 0) goto L_0x00fa
            r6.setAccountId$media_release(r8)
            r6.setLastUpdateTimeStamp(r9)
        L_0x00fa:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2.a(java.lang.String, org.json.JSONObject, java.lang.String, long):com.inmobi.commons.core.configs.Config");
    }
}
