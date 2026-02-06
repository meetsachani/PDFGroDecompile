package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.services.h0;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: com.moloco.sdk.internal.services.bidtoken.providers.OooO0o0  reason: case insensitive filesystem */
public final class C6908OooO0o0 {
    public final h0 HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final String eyd3OXAZgV;

    public C6908OooO0o0(h0 h0Var, String str, String str2) {
        this.HISPj7KHQ7 = h0Var;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = str2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.moloco.sdk.internal.services.bidtoken.providers.C6908OooO0o0) r5;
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
            boolean r1 = r5 instanceof com.moloco.sdk.internal.services.bidtoken.providers.C6908OooO0o0
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.moloco.sdk.internal.services.bidtoken.providers.OooO0o0 r5 = (com.moloco.sdk.internal.services.bidtoken.providers.C6908OooO0o0) r5
            com.moloco.sdk.internal.services.h0 r1 = r5.HISPj7KHQ7
            com.moloco.sdk.internal.services.h0 r3 = r4.HISPj7KHQ7
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            java.lang.String r1 = r4.Wja3o2vx62
            java.lang.String r3 = r5.Wja3o2vx62
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 != 0) goto L_0x001e
            return r2
        L_0x001e:
            java.lang.String r1 = r4.eyd3OXAZgV
            java.lang.String r5 = r5.eyd3OXAZgV
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r5)
            if (r5 != 0) goto L_0x0029
            return r2
        L_0x0029:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.providers.C6908OooO0o0.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i = 0;
        h0 h0Var = this.HISPj7KHQ7;
        int hashCode = (h0Var == null ? 0 : h0Var.hashCode()) * 31;
        String str = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eyd3OXAZgV;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceSignalInfo(orientation=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", locale=");
        sb.append(this.Wja3o2vx62);
        sb.append(", keyboardLocale=");
        return OooOOO0.OooO0OO(sb, this.eyd3OXAZgV, ')');
    }
}
