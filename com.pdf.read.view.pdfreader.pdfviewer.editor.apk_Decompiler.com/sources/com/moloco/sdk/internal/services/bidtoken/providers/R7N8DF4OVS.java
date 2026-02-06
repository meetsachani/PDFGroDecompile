package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.services.z;

public final class R7N8DF4OVS {
    public final z HISPj7KHQ7;
    public final Integer Wja3o2vx62;

    public R7N8DF4OVS(z zVar, Integer num) {
        this.HISPj7KHQ7 = zVar;
        this.Wja3o2vx62 = num;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS) r5;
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
            boolean r1 = r5 instanceof com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS r5 = (com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS) r5
            com.moloco.sdk.internal.services.z r1 = r5.HISPj7KHQ7
            com.moloco.sdk.internal.services.z r3 = r4.HISPj7KHQ7
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            java.lang.Integer r1 = r4.Wja3o2vx62
            java.lang.Integer r5 = r5.Wja3o2vx62
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r5)
            if (r5 != 0) goto L_0x001e
            return r2
        L_0x001e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i = 0;
        z zVar = this.HISPj7KHQ7;
        int hashCode = (zVar == null ? 0 : zVar.hashCode()) * 31;
        Integer num = this.Wja3o2vx62;
        if (num != null) {
            i = num.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "AudioSignal(muteSwitchState=" + this.HISPj7KHQ7 + ", mediaVolume=" + this.Wja3o2vx62 + ')';
    }
}
