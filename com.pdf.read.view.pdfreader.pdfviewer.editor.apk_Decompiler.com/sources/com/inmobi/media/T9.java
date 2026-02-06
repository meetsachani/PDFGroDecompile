package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class T9 extends yd {
    public final AdConfig.ViewabilityConfig n;
    public final int o = 100;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public T9(sd sdVar, AdConfig.ViewabilityConfig viewabilityConfig, byte b2, C5810f5 f5Var) {
        super(sdVar, b2, f5Var);
        C8255OooO0o0.OooOOO0(sdVar, "visibilityChecker");
        this.n = viewabilityConfig;
    }

    public int c() {
        AdConfig.ViewabilityConfig viewabilityConfig = this.n;
        return viewabilityConfig != null ? viewabilityConfig.getVisibilityThrottleMillis() : this.o;
    }

    public final void d() {
        g();
    }
}
