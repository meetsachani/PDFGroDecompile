package com.moloco.sdk.internal.services;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OooO00o {
    public final float BsUTWEAMAI;
    public final float DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int R7N8DF4OVS;
    public final float SJowARcXwM;
    public final float Wja3o2vx62;
    public final float cWbN6pumKk;
    public final int eyd3OXAZgV;

    public OooO00o(float f, float f2, float f3, float f4, float f5, int i, int i2, int i3) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = f;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = f2;
        this.BsUTWEAMAI = f3;
        this.R7N8DF4OVS = i3;
        this.cWbN6pumKk = f4;
        this.SJowARcXwM = f5;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.moloco.sdk.internal.services.OooO00o) r5;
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
            boolean r1 = r5 instanceof com.moloco.sdk.internal.services.OooO00o
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.moloco.sdk.internal.services.OooO00o r5 = (com.moloco.sdk.internal.services.OooO00o) r5
            int r1 = r5.HISPj7KHQ7
            int r3 = r4.HISPj7KHQ7
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            float r1 = r4.Wja3o2vx62
            float r3 = r5.Wja3o2vx62
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L_0x001e
            return r2
        L_0x001e:
            int r1 = r4.eyd3OXAZgV
            int r3 = r5.eyd3OXAZgV
            if (r1 == r3) goto L_0x0025
            return r2
        L_0x0025:
            float r1 = r4.DxDJysLV5r
            float r3 = r5.DxDJysLV5r
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L_0x0030
            return r2
        L_0x0030:
            float r1 = r4.BsUTWEAMAI
            float r3 = r5.BsUTWEAMAI
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L_0x003b
            return r2
        L_0x003b:
            int r1 = r4.R7N8DF4OVS
            int r3 = r5.R7N8DF4OVS
            if (r1 == r3) goto L_0x0042
            return r2
        L_0x0042:
            float r1 = r4.cWbN6pumKk
            float r3 = r5.cWbN6pumKk
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L_0x004d
            return r2
        L_0x004d:
            float r1 = r4.SJowARcXwM
            float r5 = r5.SJowARcXwM
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L_0x0058
            return r2
        L_0x0058:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.OooO00o.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Float.hashCode(this.SJowARcXwM) + C0810OooO0o.HISPj7KHQ7(this.cWbN6pumKk, C0810OooO0o.Wja3o2vx62(this.R7N8DF4OVS, C0810OooO0o.HISPj7KHQ7(this.BsUTWEAMAI, C0810OooO0o.HISPj7KHQ7(this.DxDJysLV5r, C0810OooO0o.Wja3o2vx62(this.eyd3OXAZgV, C0810OooO0o.HISPj7KHQ7(this.Wja3o2vx62, Integer.hashCode(this.HISPj7KHQ7) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenInfo(screenWidthPx=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", screenWidthDp=");
        sb.append(this.Wja3o2vx62);
        sb.append(", screenHeightPx=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", screenHeightDp=");
        sb.append(this.DxDJysLV5r);
        sb.append(", density=");
        sb.append(this.BsUTWEAMAI);
        sb.append(", dpi=");
        sb.append(this.R7N8DF4OVS);
        sb.append(", xdpi=");
        sb.append(this.cWbN6pumKk);
        sb.append(", ydpi=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.SJowARcXwM, ')');
    }
}
