package com.inmobi.media;

import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.s6  reason: case insensitive filesystem */
public final class C6003s6 extends Lambda implements Function0 {
    public static final C6003s6 a = new C6003s6();

    public C6003s6() {
        super(0);
    }

    public final Object invoke() {
        LinkedHashMap linkedHashMap = K2.a;
        return ((TelemetryConfig) V4.a("telemetry", "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig", (J2) null)).getLpConfig();
    }
}
