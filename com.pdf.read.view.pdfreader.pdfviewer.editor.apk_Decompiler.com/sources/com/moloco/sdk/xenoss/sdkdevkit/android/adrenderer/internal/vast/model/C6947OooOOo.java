package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import androidx.core.app.NotificationCompat;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOo  reason: case insensitive filesystem */
public final class C6947OooOOo {
    public final v HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final OooOOOO eyd3OXAZgV;

    public C6947OooOOo(v vVar, String str, OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(vVar, NotificationCompat.CATEGORY_EVENT);
        C8255OooO0o0.OooOOO0(str, "url");
        this.HISPj7KHQ7 = vVar;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = oooOOOO;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6947OooOOo) r5;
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
            boolean r1 = r5 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6947OooOOo
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOo r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6947OooOOo) r5
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r1 = r5.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r3 = r4.HISPj7KHQ7
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            java.lang.String r1 = r4.Wja3o2vx62
            java.lang.String r3 = r5.Wja3o2vx62
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 != 0) goto L_0x001e
            return r2
        L_0x001e:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOOO r1 = r4.eyd3OXAZgV
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOOO r5 = r5.eyd3OXAZgV
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r5)
            if (r5 != 0) goto L_0x0029
            return r2
        L_0x0029:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6947OooOOo.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int HISPj7KHQ72 = OooOOO0.HISPj7KHQ7(this.HISPj7KHQ7.hashCode() * 31, 31, this.Wja3o2vx62);
        OooOOOO oooOOOO = this.eyd3OXAZgV;
        return HISPj7KHQ72 + (oooOOOO == null ? 0 : oooOOOO.hashCode());
    }

    public final String toString() {
        return "Tracking(event=" + this.HISPj7KHQ7 + ", url=" + this.Wja3o2vx62 + ", offset=" + this.eyd3OXAZgV + ')';
    }
}
