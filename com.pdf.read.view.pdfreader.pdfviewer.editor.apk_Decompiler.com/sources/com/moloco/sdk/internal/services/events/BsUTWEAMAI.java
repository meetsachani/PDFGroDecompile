package com.moloco.sdk.internal.services.events;

import oOOO0O0O.o000ooo0.OooOOO0;

public final class BsUTWEAMAI {
    public final String DxDJysLV5r;
    public final boolean HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    public final String eyd3OXAZgV;

    public BsUTWEAMAI(String str, String str2, boolean z, boolean z2) {
        this.HISPj7KHQ7 = z;
        this.Wja3o2vx62 = z2;
        this.eyd3OXAZgV = str;
        this.DxDJysLV5r = str2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.moloco.sdk.internal.services.events.BsUTWEAMAI) r5;
        r1 = r5.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof com.moloco.sdk.internal.services.events.BsUTWEAMAI
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.moloco.sdk.internal.services.events.BsUTWEAMAI r5 = (com.moloco.sdk.internal.services.events.BsUTWEAMAI) r5
            boolean r1 = r5.HISPj7KHQ7
            boolean r3 = r4.HISPj7KHQ7
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            boolean r1 = r4.Wja3o2vx62
            boolean r3 = r5.Wja3o2vx62
            if (r1 == r3) goto L_0x001a
            return r2
        L_0x001a:
            java.lang.String r1 = r4.eyd3OXAZgV
            java.lang.String r3 = r5.eyd3OXAZgV
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 != 0) goto L_0x0025
            return r2
        L_0x0025:
            java.lang.String r1 = r4.DxDJysLV5r
            java.lang.String r5 = r5.DxDJysLV5r
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r5)
            if (r5 != 0) goto L_0x0030
            return r2
        L_0x0030:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.events.BsUTWEAMAI.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        boolean z = true;
        boolean z2 = this.HISPj7KHQ7;
        if (z2) {
            z2 = true;
        }
        int i = (z2 ? 1 : 0) * true;
        boolean z3 = this.Wja3o2vx62;
        if (!z3) {
            z = z3;
        }
        return this.DxDJysLV5r.hashCode() + OooOOO0.HISPj7KHQ7((i + (z ? 1 : 0)) * 31, 31, this.eyd3OXAZgV);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserEventConfig(eventReportingEnabled=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", userTrackingEnabled=");
        sb.append(this.Wja3o2vx62);
        sb.append(", appForegroundUrl=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", appBackgroundUrl=");
        return OooOOO0.OooO0OO(sb, this.DxDJysLV5r, ')');
    }
}
