package com.moloco.sdk.internal.error;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.OooO0o;
import com.moloco.sdk.internal.services.config.HISPj7KHQ7;
import java.util.LinkedHashMap;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

public final class Wja3o2vx62 {
    public final HISPj7KHQ7 HISPj7KHQ7;
    public final com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 Wja3o2vx62;

    public Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "configService");
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.Wja3o2vx62 = wja3o2vx62;
    }

    public final void HISPj7KHQ7(String str, HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(str, "error");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "errorMetadata");
        HISPj7KHQ7 hISPj7KHQ72 = this.HISPj7KHQ7;
        hISPj7KHQ72.getClass();
        LinkedHashMap linkedHashMap = hISPj7KHQ72.Wja3o2vx62;
        if (!linkedHashMap.containsKey("ReportSDKError")) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ErrorReportingServiceImpl", "Error reporting is disabled. Tried to report error: ".concat(str), (Throwable) null, false, 12, (Object) null);
            return;
        }
        String str2 = (String) linkedHashMap.get("ReportSDKError");
        if (str2 == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "ErrorReportingServiceImpl", "Error reporting is enabled but with invalid url", (Throwable) null, false, 12, (Object) null);
            return;
        }
        com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx62 = this.Wja3o2vx62;
        wja3o2vx62.getClass();
        ((OooO0o) wja3o2vx62.o0000OO).getClass();
        String o00oO0o = C8337OooOOo0.o00oO0o(C8337OooOOo0.o00oO0o(str2, "[ERROR_CODE]", str, false), "[HAPPENED_AT_TS]", String.valueOf(System.currentTimeMillis()), false);
        String str3 = hISPj7KHQ7.HISPj7KHQ7;
        if (str3 != null) {
            o00oO0o = C8337OooOOo0.o00oO0o(o00oO0o, "[MTID]", str3, false);
        }
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "ErrorReportingApi", OooOOO0.OooO0O0("Reporting error: ", str, " to url: ", o00oO0o), (Throwable) null, false, 12, (Object) null);
        ((com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HISPj7KHQ7) wja3o2vx62.o0000OOO).Wja3o2vx62.a(o00oO0o);
    }
}
