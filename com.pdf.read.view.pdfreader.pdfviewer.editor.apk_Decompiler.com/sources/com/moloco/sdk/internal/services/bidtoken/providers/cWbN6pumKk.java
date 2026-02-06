package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk implements OooO00o {
    public final OooOO0 HISPj7KHQ7;
    public R7N8DF4OVS Wja3o2vx62 = HISPj7KHQ7();

    public cWbN6pumKk(OooOO0 oooOO0) {
        C8255OooO0o0.OooOOO0(oooOO0, "audioService");
        this.HISPj7KHQ7 = oooOO0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x003f A[Catch:{ Exception -> 0x004e }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0045 A[Catch:{ Exception -> 0x004e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS HISPj7KHQ7() {
        /*
            r9 = this;
            com.moloco.sdk.internal.services.OooOO0 r0 = r9.HISPj7KHQ7
            r1 = 0
            com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS r2 = new com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS     // Catch:{ Exception -> 0x004e }
            android.media.AudioManager r3 = r0.HISPj7KHQ7     // Catch:{ Exception -> 0x004e }
            if (r3 == 0) goto L_0x0012
            int r3 = r3.getRingerMode()     // Catch:{ Exception -> 0x004e }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ Exception -> 0x004e }
            goto L_0x0013
        L_0x0012:
            r3 = r1
        L_0x0013:
            if (r3 != 0) goto L_0x0016
            goto L_0x001f
        L_0x0016:
            int r4 = r3.intValue()     // Catch:{ Exception -> 0x004e }
            if (r4 != 0) goto L_0x001f
            com.moloco.sdk.internal.services.z r3 = com.moloco.sdk.internal.services.z.SILENT     // Catch:{ Exception -> 0x004e }
            goto L_0x003b
        L_0x001f:
            if (r3 != 0) goto L_0x0022
            goto L_0x002c
        L_0x0022:
            int r4 = r3.intValue()     // Catch:{ Exception -> 0x004e }
            r5 = 1
            if (r4 != r5) goto L_0x002c
            com.moloco.sdk.internal.services.z r3 = com.moloco.sdk.internal.services.z.VIBRATE     // Catch:{ Exception -> 0x004e }
            goto L_0x003b
        L_0x002c:
            if (r3 != 0) goto L_0x002f
            goto L_0x0039
        L_0x002f:
            int r3 = r3.intValue()     // Catch:{ Exception -> 0x004e }
            r4 = 2
            if (r3 != r4) goto L_0x0039
            com.moloco.sdk.internal.services.z r3 = com.moloco.sdk.internal.services.z.c     // Catch:{ Exception -> 0x004e }
            goto L_0x003b
        L_0x0039:
            com.moloco.sdk.internal.services.z r3 = com.moloco.sdk.internal.services.z.c     // Catch:{ Exception -> 0x004e }
        L_0x003b:
            android.media.AudioManager r0 = r0.HISPj7KHQ7     // Catch:{ Exception -> 0x004e }
            if (r0 == 0) goto L_0x0045
            r4 = 3
            int r0 = r0.getStreamVolume(r4)     // Catch:{ Exception -> 0x004e }
            goto L_0x0046
        L_0x0045:
            r0 = 0
        L_0x0046:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ Exception -> 0x004e }
            r2.<init>(r3, r0)     // Catch:{ Exception -> 0x004e }
            return r2
        L_0x004e:
            r0 = move-exception
            r5 = r0
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r7 = 8
            r8 = 0
            java.lang.String r3 = "AudSignalProvider"
            java.lang.String r4 = "[CBT] AS Error"
            r6 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r2, r3, r4, r5, r6, r7, r8)
            com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS r0 = new com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS
            r0.<init>(r1, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.providers.cWbN6pumKk.HISPj7KHQ7():com.moloco.sdk.internal.services.bidtoken.providers.R7N8DF4OVS");
    }

    public final void a() {
        this.Wja3o2vx62 = HISPj7KHQ7();
    }

    public final boolean b() {
        R7N8DF4OVS HISPj7KHQ72 = HISPj7KHQ7();
        boolean z = !HISPj7KHQ72.equals(this.Wja3o2vx62);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "AudSignalProvider", "[CBT] needsRefresh: " + z + ", with current: " + HISPj7KHQ72 + ", cached: " + this.Wja3o2vx62, false, 4, (Object) null);
        return z;
    }

    public final String c() {
        return "AudSignalProvider";
    }
}
