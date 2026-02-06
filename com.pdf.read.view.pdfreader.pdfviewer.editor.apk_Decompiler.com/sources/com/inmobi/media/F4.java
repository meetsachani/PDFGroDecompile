package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;

public final class F4 extends T9 {
    public final int p = 1000;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public F4(com.inmobi.commons.core.configs.AdConfig.ViewabilityConfig r3, byte r4, com.inmobi.media.C5810f5 r5) {
        /*
            r2 = this;
            com.inmobi.media.z4 r0 = com.inmobi.media.C4.k
            java.lang.String r1 = "visibilityChecker"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            r2.<init>(r0, r3, r4, r5)
            r3 = 1000(0x3e8, float:1.401E-42)
            r2.p = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.F4.<init>(com.inmobi.commons.core.configs.AdConfig$ViewabilityConfig, byte, com.inmobi.media.f5):void");
    }

    public final int c() {
        AdConfig.ViewabilityConfig viewabilityConfig = this.n;
        return viewabilityConfig != null ? viewabilityConfig.getWebVisibilityThrottleMillis() : this.p;
    }
}
