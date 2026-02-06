package com.moloco.sdk.common_adapter_internal;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class HISPj7KHQ7 {
    public final int BsUTWEAMAI;
    public final float DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final float R7N8DF4OVS;
    public final int Wja3o2vx62;
    public final float eyd3OXAZgV;

    public HISPj7KHQ7(int i, int i2, float f, float f2, int i3, float f3) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = f;
        this.DxDJysLV5r = f2;
        this.BsUTWEAMAI = i3;
        this.R7N8DF4OVS = f3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.moloco.sdk.common_adapter_internal.HISPj7KHQ7) r5;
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
            boolean r1 = r5 instanceof com.moloco.sdk.common_adapter_internal.HISPj7KHQ7
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.moloco.sdk.common_adapter_internal.HISPj7KHQ7 r5 = (com.moloco.sdk.common_adapter_internal.HISPj7KHQ7) r5
            int r1 = r5.HISPj7KHQ7
            int r3 = r4.HISPj7KHQ7
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            int r1 = r4.Wja3o2vx62
            int r3 = r5.Wja3o2vx62
            if (r1 == r3) goto L_0x001a
            return r2
        L_0x001a:
            float r1 = r4.eyd3OXAZgV
            float r3 = r5.eyd3OXAZgV
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L_0x0025
            return r2
        L_0x0025:
            float r1 = r4.DxDJysLV5r
            float r3 = r5.DxDJysLV5r
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L_0x0030
            return r2
        L_0x0030:
            int r1 = r4.BsUTWEAMAI
            int r3 = r5.BsUTWEAMAI
            if (r1 == r3) goto L_0x0037
            return r2
        L_0x0037:
            float r1 = r4.R7N8DF4OVS
            float r5 = r5.R7N8DF4OVS
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L_0x0042
            return r2
        L_0x0042:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.common_adapter_internal.HISPj7KHQ7.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Float.hashCode(this.R7N8DF4OVS) + C0810OooO0o.Wja3o2vx62(this.BsUTWEAMAI, C0810OooO0o.HISPj7KHQ7(this.DxDJysLV5r, C0810OooO0o.HISPj7KHQ7(this.eyd3OXAZgV, C0810OooO0o.Wja3o2vx62(this.Wja3o2vx62, Integer.hashCode(this.HISPj7KHQ7) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenData(widthPx=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", heightPx=");
        sb.append(this.Wja3o2vx62);
        sb.append(", widthDp=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", heightDp=");
        sb.append(this.DxDJysLV5r);
        sb.append(", dpi=");
        sb.append(this.BsUTWEAMAI);
        sb.append(", pxRatio=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.R7N8DF4OVS, ')');
    }
}
