package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS {
    public final DxDJysLV5r DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final Set Wja3o2vx62;
    public final boolean eyd3OXAZgV;

    public R7N8DF4OVS(int i, Set set, boolean z, DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(set, "usedVastAdTagUrls");
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = set;
        this.eyd3OXAZgV = z;
        this.DxDJysLV5r = dxDJysLV5r;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.R7N8DF4OVS) r5;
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
            boolean r1 = r5 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.R7N8DF4OVS
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.R7N8DF4OVS r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.R7N8DF4OVS) r5
            int r1 = r5.HISPj7KHQ7
            int r3 = r4.HISPj7KHQ7
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            java.util.Set r1 = r4.Wja3o2vx62
            java.util.Set r3 = r5.Wja3o2vx62
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 != 0) goto L_0x001e
            return r2
        L_0x001e:
            boolean r1 = r4.eyd3OXAZgV
            boolean r3 = r5.eyd3OXAZgV
            if (r1 == r3) goto L_0x0025
            return r2
        L_0x0025:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.DxDJysLV5r r1 = r4.DxDJysLV5r
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.DxDJysLV5r r5 = r5.DxDJysLV5r
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r5)
            if (r5 != 0) goto L_0x0030
            return r2
        L_0x0030:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.R7N8DF4OVS.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode = (this.Wja3o2vx62.hashCode() + (Integer.hashCode(this.HISPj7KHQ7) * 31)) * 31;
        boolean z = this.eyd3OXAZgV;
        if (z) {
            z = true;
        }
        return this.DxDJysLV5r.hashCode() + ((hashCode + (z ? 1 : 0)) * 31);
    }

    public final String toString() {
        return "WrapperChainParams(wrapperDepth=" + this.HISPj7KHQ7 + ", usedVastAdTagUrls=" + this.Wja3o2vx62 + ", followAdditionalWrappers=" + this.eyd3OXAZgV + ", aggregatedWrapperChainData=" + this.DxDJysLV5r + ')';
    }
}
