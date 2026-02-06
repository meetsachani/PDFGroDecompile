package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation;

import com.ironsource.d9;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 {
    public final a HISPj7KHQ7;
    public final boolean Wja3o2vx62;

    public Wja3o2vx62(a aVar, boolean z) {
        C8255OooO0o0.OooOOO0(aVar, d9.h.n);
        this.HISPj7KHQ7 = aVar;
        this.Wja3o2vx62 = z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.Wja3o2vx62) r5;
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
            boolean r1 = r5 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.Wja3o2vx62
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.Wja3o2vx62 r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.Wja3o2vx62) r5
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a r1 = r5.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a r3 = r4.HISPj7KHQ7
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            boolean r1 = r4.Wja3o2vx62
            boolean r5 = r5.Wja3o2vx62
            if (r1 == r5) goto L_0x001a
            return r2
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.Wja3o2vx62.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode = this.HISPj7KHQ7.hashCode() * 31;
        boolean z = this.Wja3o2vx62;
        if (z) {
            z = true;
        }
        return hashCode + (z ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrientationSettings(orientation=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", allowOrientationChange=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.Wja3o2vx62, ')');
    }
}
