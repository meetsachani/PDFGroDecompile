package com.inmobi.media;

import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.j7  reason: case insensitive filesystem */
public final class C5872j7 extends Thread {
    public final WeakReference a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C6018t7 f4518b;

    public C5872j7(C6018t7 t7Var, C6018t7 t7Var2) {
        C8255OooO0o0.OooOOO0(t7Var2, "originalContainer");
        this.f4518b = t7Var;
        this.a = new WeakReference(t7Var2);
    }

    /* JADX WARNING: type inference failed for: r18v1 */
    /* JADX WARNING: type inference failed for: r2v25, types: [com.inmobi.media.t7] */
    /* JADX WARNING: type inference failed for: r2v26, types: [com.inmobi.media.A8] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0110  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r21 = this;
            r1 = r21
            com.inmobi.media.t7 r0 = r1.f4518b
            android.app.Activity r3 = r0.f()
            java.lang.String r15 = "access$getTAG$p(...)"
            if (r3 != 0) goto L_0x0014
            com.inmobi.media.t7 r0 = r1.f4518b
            java.lang.String r0 = r0.m
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r15)
            return
        L_0x0014:
            java.lang.ref.WeakReference r0 = r1.a
            java.lang.Object r0 = r0.get()
            com.inmobi.media.t7 r0 = (com.inmobi.media.C6018t7) r0
            if (r0 == 0) goto L_0x0129
            boolean r2 = r0.t
            if (r2 == 0) goto L_0x0024
            goto L_0x0129
        L_0x0024:
            com.inmobi.media.P7 r7 = r0.f4569b     // Catch:{ Exception -> 0x00eb }
            org.json.JSONArray r2 = r7.f     // Catch:{ Exception -> 0x00eb }
            if (r2 == 0) goto L_0x0030
            boolean r2 = com.inmobi.media.C6083y2.a((org.json.JSONArray) r2)     // Catch:{ Exception -> 0x00eb }
            if (r2 == 0) goto L_0x0033
        L_0x0030:
            r5 = r15
            goto L_0x0102
        L_0x0033:
            com.inmobi.media.t7 r2 = r1.f4518b     // Catch:{ Exception -> 0x00eb }
            java.lang.String r2 = r2.m     // Catch:{ Exception -> 0x00eb }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r15)     // Catch:{ Exception -> 0x00eb }
            org.json.JSONObject r6 = r7.e()     // Catch:{ Exception -> 0x00eb }
            if (r6 != 0) goto L_0x0041
            return
        L_0x0041:
            com.inmobi.media.t7 r2 = r1.f4518b     // Catch:{ Exception -> 0x00eb }
            byte r5 = r2.a     // Catch:{ Exception -> 0x00eb }
            if (r5 != 0) goto L_0x004a
            r4 = 1
        L_0x0048:
            r8 = r4
            goto L_0x004c
        L_0x004a:
            r4 = 0
            goto L_0x0048
        L_0x004c:
            com.inmobi.media.P7 r11 = new com.inmobi.media.P7     // Catch:{ Exception -> 0x00eb }
            com.inmobi.commons.core.configs.AdConfig r9 = r2.s     // Catch:{ Exception -> 0x00eb }
            com.inmobi.media.f5 r10 = r2.j     // Catch:{ Exception -> 0x00eb }
            r4 = r11
            r4.<init>((int) r5, (org.json.JSONObject) r6, (com.inmobi.media.P7) r7, (boolean) r8, (com.inmobi.commons.core.configs.AdConfig) r9, (com.inmobi.media.C5810f5) r10)     // Catch:{ Exception -> 0x00eb }
            boolean r2 = r11.f()     // Catch:{ Exception -> 0x00eb }
            if (r2 == 0) goto L_0x00ee
            com.inmobi.media.t7 r2 = r1.f4518b     // Catch:{ Exception -> 0x00eb }
            java.lang.String r6 = r2.getImpressionId()     // Catch:{ Exception -> 0x00eb }
            com.inmobi.media.t7 r2 = r1.f4518b     // Catch:{ Exception -> 0x00eb }
            com.inmobi.commons.core.configs.AdConfig r8 = r2.s     // Catch:{ Exception -> 0x00eb }
            long r9 = r2.e     // Catch:{ Exception -> 0x00eb }
            boolean r12 = r2.f     // Catch:{ Exception -> 0x00eb }
            java.lang.String r13 = r2.getCreativeId()     // Catch:{ Exception -> 0x00eb }
            com.inmobi.media.t7 r2 = r1.f4518b     // Catch:{ Exception -> 0x00eb }
            com.inmobi.media.u6 r14 = r2.i     // Catch:{ Exception -> 0x00eb }
            com.inmobi.media.f5 r7 = r2.j     // Catch:{ Exception -> 0x00eb }
            java.lang.String r2 = "adImpressionId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r2)     // Catch:{ Exception -> 0x00eb }
            java.lang.String r2 = "adConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r2)     // Catch:{ Exception -> 0x00eb }
            java.lang.String r2 = "creativeId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r2)     // Catch:{ Exception -> 0x00eb }
            java.util.ArrayList r2 = r11.c()     // Catch:{ Exception -> 0x00eb }
            java.lang.String r4 = "VIDEO"
            boolean r2 = r2.contains(r4)     // Catch:{ Exception -> 0x00eb }
            r4 = 0
            r16 = 0
            r17 = 0
            if (r2 == 0) goto L_0x00b4
            com.inmobi.media.A8 r18 = new com.inmobi.media.A8     // Catch:{ Exception -> 0x00b0 }
            r2 = r18
            r5 = r11
            r19 = r7
            r7 = r16
            r11 = r12
            r12 = r13
            r13 = r17
            r20 = r15
            r15 = r19
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x00ab }
        L_0x00a8:
            r2 = r18
            goto L_0x00c9
        L_0x00ab:
            r0 = move-exception
        L_0x00ac:
            r5 = r20
            goto L_0x010a
        L_0x00b0:
            r0 = move-exception
            r20 = r15
            goto L_0x00ac
        L_0x00b4:
            r19 = r7
            r20 = r15
            com.inmobi.media.t7 r18 = new com.inmobi.media.t7     // Catch:{ Exception -> 0x00ab }
            r2 = r18
            r5 = r11
            r7 = r16
            r11 = r12
            r12 = r13
            r13 = r17
            r15 = r19
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x00ab }
            goto L_0x00a8
        L_0x00c9:
            com.inmobi.media.Ya r3 = r0.H     // Catch:{ Exception -> 0x00ab }
            r2.H = r3     // Catch:{ Exception -> 0x00ab }
            r2.v = r0     // Catch:{ Exception -> 0x00ab }
            com.inmobi.media.t7 r3 = r1.f4518b     // Catch:{ Exception -> 0x00ab }
            com.inmobi.media.f5 r4 = r3.j     // Catch:{ Exception -> 0x00ab }
            if (r4 == 0) goto L_0x00e6
            java.lang.String r3 = r3.m     // Catch:{ Exception -> 0x00ab }
            r5 = r20
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r5)     // Catch:{ Exception -> 0x00e4 }
            java.lang.String r6 = "End-card container built successfully ..."
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4     // Catch:{ Exception -> 0x00e4 }
            r4.a(r3, r6)     // Catch:{ Exception -> 0x00e4 }
            goto L_0x00e8
        L_0x00e4:
            r0 = move-exception
            goto L_0x010a
        L_0x00e6:
            r5 = r20
        L_0x00e8:
            r0.J = r2     // Catch:{ Exception -> 0x00e4 }
            goto L_0x0129
        L_0x00eb:
            r0 = move-exception
            r5 = r15
            goto L_0x010a
        L_0x00ee:
            r5 = r15
            com.inmobi.media.t7 r0 = r1.f4518b     // Catch:{ Exception -> 0x00e4 }
            com.inmobi.media.f5 r2 = r0.j     // Catch:{ Exception -> 0x00e4 }
            if (r2 == 0) goto L_0x0129
            java.lang.String r0 = r0.m     // Catch:{ Exception -> 0x00e4 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)     // Catch:{ Exception -> 0x00e4 }
            java.lang.String r3 = "Invalid data model for end-card container! End card will not be shown ..."
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2     // Catch:{ Exception -> 0x00e4 }
            r2.b(r0, r3)     // Catch:{ Exception -> 0x00e4 }
            goto L_0x0129
        L_0x0102:
            com.inmobi.media.t7 r0 = r1.f4518b     // Catch:{ Exception -> 0x00e4 }
            java.lang.String r0 = r0.m     // Catch:{ Exception -> 0x00e4 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)     // Catch:{ Exception -> 0x00e4 }
            return
        L_0x010a:
            com.inmobi.media.t7 r2 = r1.f4518b
            com.inmobi.media.f5 r3 = r2.j
            if (r3 == 0) goto L_0x011c
            java.lang.String r2 = r2.m
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r5)
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            java.lang.String r4 = "Encountered unexpected error in EndCardBuilder: "
            r3.a(r2, r4, r0)
        L_0x011c:
            com.inmobi.media.w5 r2 = com.inmobi.media.C6058w5.a
            java.lang.String r2 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r2)
            com.inmobi.media.g6 r2 = com.inmobi.media.C6058w5.d
            r2.a((com.inmobi.media.C5777d2) r0)
        L_0x0129:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5872j7.run():void");
    }
}
