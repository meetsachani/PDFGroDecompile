package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

public final class OyIbF7L6XB {
    public final int HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    public final double eyd3OXAZgV;

    public OyIbF7L6XB(int i, boolean z, double d) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = z;
        this.eyd3OXAZgV = d;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r8 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB) r8;
        r1 = r8.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r8 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB r8 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB) r8
            int r1 = r8.HISPj7KHQ7
            int r3 = r7.HISPj7KHQ7
            if (r3 == r1) goto L_0x0013
            return r2
        L_0x0013:
            boolean r1 = r7.Wja3o2vx62
            boolean r3 = r8.Wja3o2vx62
            if (r1 == r3) goto L_0x001a
            return r2
        L_0x001a:
            double r3 = r7.eyd3OXAZgV
            double r5 = r8.eyd3OXAZgV
            int r8 = java.lang.Double.compare(r3, r5)
            if (r8 == 0) goto L_0x0025
            return r2
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.HISPj7KHQ7) * 31;
        boolean z = this.Wja3o2vx62;
        if (z) {
            z = true;
        }
        int hashCode2 = Double.hashCode(this.eyd3OXAZgV);
        return Integer.hashCode(209715200) + ((hashCode2 + ((hashCode + (z ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "MediaConfig(chunkSize=" + this.HISPj7KHQ7 + ", isStreamingEnabled=" + this.Wja3o2vx62 + ", minStreamingPlayableDurationOnTimeoutSecs=" + this.eyd3OXAZgV + ", mediaCacheDiskCleanUpLimit=209715200)";
    }
}
