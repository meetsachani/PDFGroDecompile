package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.b3  reason: case insensitive filesystem */
public final class C5748b3 implements J2 {
    public final void a(Config config) {
        C8255OooO0o0.OooOOO0(config, "config");
        synchronized (this) {
            C5763c3 c3Var = C5763c3.a;
            SignalsConfig signalsConfig = (SignalsConfig) config;
            C5763c3.d = signalsConfig;
            C5763c3.f = C5734a4.a(signalsConfig.getAK());
            c3Var.b();
            Unit unit = Unit.INSTANCE;
        }
    }
}
