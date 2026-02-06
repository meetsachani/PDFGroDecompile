package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.internal.services.bidtoken.providers.OooOO0o  reason: case insensitive filesystem */
public final class C6911OooOO0o implements OooO00o {
    public final cWbN6pumKk HISPj7KHQ7;
    public OooOO0O Wja3o2vx62 = HISPj7KHQ7();

    public C6911OooOO0o(cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "networkInfoService");
        this.HISPj7KHQ7 = cwbn6pumkk;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0049 A[Catch:{ Exception -> 0x009b }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0078 A[Catch:{ Exception -> 0x009b }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.moloco.sdk.internal.services.bidtoken.providers.OooOO0O HISPj7KHQ7() {
        /*
            r13 = this;
            java.lang.String r0 = "null cannot be cast to non-null type android.telephony.TelephonyManager"
            java.lang.String r1 = "phone"
            com.moloco.sdk.internal.services.cWbN6pumKk r2 = r13.HISPj7KHQ7
            java.lang.String r3 = "[CBT] NIS providing "
            r4 = 0
            com.moloco.sdk.internal.services.bidtoken.providers.OooOO0O r5 = new com.moloco.sdk.internal.services.bidtoken.providers.OooOO0O     // Catch:{ Exception -> 0x009b }
            android.content.Context r6 = r2.HISPj7KHQ7     // Catch:{ Exception -> 0x009b }
            java.lang.Object r6 = r6.getSystemService(r1)     // Catch:{ Exception -> 0x009b }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r6, r0)     // Catch:{ Exception -> 0x009b }
            android.telephony.TelephonyManager r6 = (android.telephony.TelephonyManager) r6     // Catch:{ Exception -> 0x009b }
            java.lang.String r6 = r6.getNetworkOperator()     // Catch:{ Exception -> 0x009b }
            r7 = 0
            r8 = 3
            if (r6 == 0) goto L_0x0037
            int r9 = r6.length()     // Catch:{ Exception -> 0x009b }
            if (r9 != 0) goto L_0x0025
            goto L_0x0037
        L_0x0025:
            java.lang.String r6 = r6.substring(r7, r8)     // Catch:{ Exception -> 0x009b }
            java.lang.String r9 = "this as java.lang.String…ing(startIndex, endIndex)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r9)     // Catch:{ Exception -> 0x009b }
            int r6 = java.lang.Integer.parseInt(r6)     // Catch:{ Exception -> 0x009b }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x009b }
            goto L_0x0038
        L_0x0037:
            r6 = r4
        L_0x0038:
            android.content.Context r9 = r2.HISPj7KHQ7     // Catch:{ Exception -> 0x009b }
            java.lang.Object r1 = r9.getSystemService(r1)     // Catch:{ Exception -> 0x009b }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r0)     // Catch:{ Exception -> 0x009b }
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch:{ Exception -> 0x009b }
            java.lang.String r0 = r1.getNetworkOperator()     // Catch:{ Exception -> 0x009b }
            if (r0 == 0) goto L_0x0062
            int r1 = r0.length()     // Catch:{ Exception -> 0x009b }
            if (r1 != 0) goto L_0x0050
            goto L_0x0062
        L_0x0050:
            java.lang.String r0 = r0.substring(r8)     // Catch:{ Exception -> 0x009b }
            java.lang.String r1 = "this as java.lang.String).substring(startIndex)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)     // Catch:{ Exception -> 0x009b }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ Exception -> 0x009b }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ Exception -> 0x009b }
            goto L_0x0063
        L_0x0062:
            r0 = r4
        L_0x0063:
            android.content.Context r1 = r2.HISPj7KHQ7     // Catch:{ Exception -> 0x009b }
            java.lang.String r9 = "connectivity"
            java.lang.Object r1 = r1.getSystemService(r9)     // Catch:{ Exception -> 0x009b }
            java.lang.String r9 = "null cannot be cast to non-null type android.net.ConnectivityManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r9)     // Catch:{ Exception -> 0x009b }
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1     // Catch:{ Exception -> 0x009b }
            int r1 = r1.getRestrictBackgroundStatus()     // Catch:{ Exception -> 0x009b }
            if (r1 != r8) goto L_0x0079
            r7 = 1
        L_0x0079:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)     // Catch:{ Exception -> 0x009b }
            oOOO0O0O.oO0oOO0O.OooO0OO r2 = r2.HISPj7KHQ7()     // Catch:{ Exception -> 0x009b }
            r5.<init>(r6, r0, r1, r2)     // Catch:{ Exception -> 0x009b }
            com.moloco.sdk.internal.MolocoLogger r7 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x009b }
            java.lang.String r8 = "NISignalProvider"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x009b }
            r0.<init>(r3)     // Catch:{ Exception -> 0x009b }
            r0.append(r5)     // Catch:{ Exception -> 0x009b }
            java.lang.String r9 = r0.toString()     // Catch:{ Exception -> 0x009b }
            r11 = 4
            r12 = 0
            r10 = 0
            com.moloco.sdk.internal.MolocoLogger.debugBuildLog$default(r7, r8, r9, r10, r11, r12)     // Catch:{ Exception -> 0x009b }
            goto L_0x00af
        L_0x009b:
            r0 = move-exception
            r8 = r0
            com.moloco.sdk.internal.MolocoLogger r5 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r10 = 8
            r11 = 0
            java.lang.String r6 = "NISignalProvider"
            java.lang.String r7 = "[CBT] NIS Error"
            r9 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r5, r6, r7, r8, r9, r10, r11)
            com.moloco.sdk.internal.services.bidtoken.providers.OooOO0O r5 = new com.moloco.sdk.internal.services.bidtoken.providers.OooOO0O
            r5.<init>(r4, r4, r4, r4)
        L_0x00af:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.providers.C6911OooOO0o.HISPj7KHQ7():com.moloco.sdk.internal.services.bidtoken.providers.OooOO0O");
    }

    public final void a() {
        this.Wja3o2vx62 = HISPj7KHQ7();
    }

    public final boolean b() {
        OooOO0O HISPj7KHQ72 = HISPj7KHQ7();
        boolean z = !HISPj7KHQ72.equals(this.Wja3o2vx62);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "NISignalProvider", "[CBT] NIS needsRefresh: " + z + ", with nis: " + HISPj7KHQ72 + ", cached: " + this.Wja3o2vx62, false, 4, (Object) null);
        return z;
    }

    public final String c() {
        return "NISignalProvider";
    }
}
