package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class eyd3OXAZgV {
    public final boolean HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    public final boolean eyd3OXAZgV;

    public eyd3OXAZgV(boolean z, boolean z2, boolean z3) {
        this.HISPj7KHQ7 = z;
        this.Wja3o2vx62 = z2;
        this.eyd3OXAZgV = z3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.eyd3OXAZgV) r5;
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
            boolean r1 = r5 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.eyd3OXAZgV
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.eyd3OXAZgV r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.eyd3OXAZgV) r5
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
            boolean r1 = r4.eyd3OXAZgV
            boolean r5 = r5.eyd3OXAZgV
            if (r1 == r5) goto L_0x0021
            return r2
        L_0x0021:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.eyd3OXAZgV.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        boolean z = true;
        boolean z2 = this.HISPj7KHQ7;
        if (z2) {
            z2 = true;
        }
        int i = (z2 ? 1 : 0) * true;
        boolean z3 = this.Wja3o2vx62;
        if (z3) {
            z3 = true;
        }
        int i2 = (i + (z3 ? 1 : 0)) * 31;
        boolean z4 = this.eyd3OXAZgV;
        if (!z4) {
            z = z4;
        }
        return i2 + (z ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayingState(isPlaying=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", isVisible=");
        sb.append(this.Wja3o2vx62);
        sb.append(", hasMore=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.eyd3OXAZgV, ')');
    }
}
