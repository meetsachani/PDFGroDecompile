package com.inmobi.media;

import android.os.Build;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.LinkedHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.qc  reason: case insensitive filesystem */
public final class C5982qc {
    public TelemetryConfig a;

    public C5982qc(TelemetryConfig telemetryConfig) {
        C8255OooO0o0.OooOOO0(telemetryConfig, "telemetryConfig");
        this.a = telemetryConfig;
    }

    public final void a(C5746b1 b1Var) {
        if (Build.VERSION.SDK_INT >= 30 && b1Var != null && b1Var.g == 6) {
            a("ANREvent", b1Var);
        }
    }

    public final void a(String str, C6072x5 x5Var) {
        if (this.a.getPriorityEventsList().contains(str) && x5Var != null && Xc.a(x5Var)) {
            C5862ic.b(str, new LinkedHashMap(), C5922mc.SDK);
        }
    }
}
