package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class HISPj7KHQ7 {
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int R7N8DF4OVS;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    public HISPj7KHQ7(int i, int i2, int i3, int i4, int i5, int i6) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = i3;
        this.DxDJysLV5r = i4;
        this.BsUTWEAMAI = i5;
        this.R7N8DF4OVS = i6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.HISPj7KHQ7) r5;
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
            boolean r1 = r5 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.HISPj7KHQ7
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.HISPj7KHQ7 r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.HISPj7KHQ7) r5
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
            int r1 = r4.eyd3OXAZgV
            int r3 = r5.eyd3OXAZgV
            if (r1 == r3) goto L_0x0021
            return r2
        L_0x0021:
            int r1 = r4.DxDJysLV5r
            int r3 = r5.DxDJysLV5r
            if (r1 == r3) goto L_0x0028
            return r2
        L_0x0028:
            int r1 = r4.BsUTWEAMAI
            int r3 = r5.BsUTWEAMAI
            if (r1 == r3) goto L_0x002f
            return r2
        L_0x002f:
            int r1 = r4.R7N8DF4OVS
            int r5 = r5.R7N8DF4OVS
            if (r1 == r5) goto L_0x0036
            return r2
        L_0x0036:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.HISPj7KHQ7.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Integer.hashCode(this.R7N8DF4OVS) + C0810OooO0o.Wja3o2vx62(this.BsUTWEAMAI, C0810OooO0o.Wja3o2vx62(this.DxDJysLV5r, C0810OooO0o.Wja3o2vx62(this.eyd3OXAZgV, C0810OooO0o.Wja3o2vx62(this.Wja3o2vx62, Integer.hashCode(this.HISPj7KHQ7) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdTouch(viewPositionX=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", viewPositionY=");
        sb.append(this.Wja3o2vx62);
        sb.append(", viewSizeHeight=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", viewSizeWidth=");
        sb.append(this.DxDJysLV5r);
        sb.append(", touchX=");
        sb.append(this.BsUTWEAMAI);
        sb.append(", touchY=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.R7N8DF4OVS, ')');
    }
}
