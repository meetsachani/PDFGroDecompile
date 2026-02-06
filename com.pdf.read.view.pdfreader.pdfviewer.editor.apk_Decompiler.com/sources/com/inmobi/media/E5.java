package com.inmobi.media;

import oOOO0O0O.o0oo0OOO.C6517DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class E5 {
    public final long a;

    public E5(long j) {
        this.a = j;
    }

    public final void a(String str, String str2, int i, long j) {
        C8255OooO0o0.OooOOO0(str, "message");
        C8255OooO0o0.OooOOO0(str2, "exitData");
        M6.a.submit(new C6517DxDJysLV5r(this, j, str, i, str2));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(12:15|16|17|18|20|21|22|23|(2:25|(1:27)(1:28))|31|33|(8:35|36|37|38|42|(2:44|45)|49|59)(1:58)) */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0150, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0159, code lost:
        r0 = kotlin.Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(r0));
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:22:0x0127 */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x013a A[Catch:{ all -> 0x0150 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0167 A[SYNTHETIC, Splitter:B:35:0x0167] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x008c A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.inmobi.media.E5 r17, long r18, java.lang.String r20, int r21, java.lang.String r22) {
        /*
            r1 = r17
            r2 = r18
            r4 = r20
            r5 = r22
            java.lang.String r0 = "this$0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "$message"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "$exitData"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.concurrent.CopyOnWriteArrayList r6 = com.inmobi.media.C5870j5.a
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            com.inmobi.media.C5 r7 = new com.inmobi.media.C5
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            com.inmobi.media.A6 r9 = com.inmobi.media.Db.d()
            int r10 = com.inmobi.media.R1.a((com.inmobi.media.R1) r9)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r10)
            r12 = 0
            r13 = 0
            java.lang.String r10 = "hasLoggerFinished=0"
            r11 = 0
            r14 = 0
            r16 = 30
            java.util.ArrayList r9 = com.inmobi.media.R1.a(r9, r10, r11, r12, r13, r14, r15, r16)
            com.inmobi.media.B5 r10 = new com.inmobi.media.B5
            r10.<init>(r7, r8)
            java.lang.String r7 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r7)
            java.util.ArrayList r9 = oOOO0O0O.oO0oO0.OooOO0.o00000o0(r9)
            java.util.Iterator r9 = r9.iterator()
        L_0x0057:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L_0x0065
            java.lang.Object r11 = r9.next()
            r10.invoke(r11)
            goto L_0x0057
        L_0x0065:
            com.inmobi.media.h5 r9 = new com.inmobi.media.h5
            r9.<init>(r6)
            java.util.ArrayList r8 = oOOO0O0O.oO0oO0.OooOO0.o00000o0(r8)
            java.util.Iterator r8 = r8.iterator()
        L_0x0072:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L_0x0080
            java.lang.Object r10 = r8.next()
            r9.invoke(r10)
            goto L_0x0072
        L_0x0080:
            r0.addAll(r6)
            java.util.Iterator r6 = r0.iterator()
            java.lang.String r0 = "iterator(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r0)
        L_0x008c:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x01c6
            java.lang.Object r0 = r6.next()
            java.lang.String r8 = "next(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r8)
            r8 = r0
            com.inmobi.media.H5 r8 = (com.inmobi.media.H5) r8
            com.inmobi.media.D5 r0 = r8.a
            com.inmobi.media.z6 r0 = r0.c
            long r9 = r0.f4597b
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 < 0) goto L_0x01c2
            long r9 = r2 - r9
            long r11 = r1.a
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 > 0) goto L_0x01c2
            java.lang.String r0 = "IncompleteLogFinalizer"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Message - "
            r9.<init>(r10)
            r9.append(r4)
            java.lang.String r10 = ", Reason - "
            r9.append(r10)
            r10 = r21
            r9.append(r10)
            java.lang.String r11 = ", Timestamp - "
            r9.append(r11)
            r9.append(r2)
            java.lang.String r11 = ", Data - "
            r9.append(r11)
            r9.append(r5)
            java.lang.String r9 = r9.toString()
            java.lang.String r11 = "message"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r11)
            com.inmobi.media.D5 r11 = r8.a     // Catch:{ Exception -> 0x0115 }
            org.json.JSONArray r11 = r11.f4340b     // Catch:{ Exception -> 0x0115 }
            com.inmobi.media.B6 r12 = com.inmobi.media.B6.ERROR     // Catch:{ Exception -> 0x0115 }
            java.text.SimpleDateFormat r13 = com.inmobi.media.E6.a     // Catch:{ Exception -> 0x0115 }
            java.lang.String r13 = "logLevel"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r13)     // Catch:{ Exception -> 0x0115 }
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ Exception -> 0x0115 }
            r12.<init>()     // Catch:{ Exception -> 0x0115 }
            java.lang.String r13 = "scope"
            java.lang.String r14 = "ERROR"
            r12.put(r13, r14)     // Catch:{ Exception -> 0x0115 }
            java.lang.String r13 = "timestamp"
            java.text.SimpleDateFormat r14 = com.inmobi.media.E6.a     // Catch:{ Exception -> 0x0115 }
            java.util.Date r15 = new java.util.Date     // Catch:{ Exception -> 0x0115 }
            r15.<init>()     // Catch:{ Exception -> 0x0115 }
            java.lang.String r14 = r14.format(r15)     // Catch:{ Exception -> 0x0115 }
            r12.put(r13, r14)     // Catch:{ Exception -> 0x0115 }
            java.lang.String r13 = "tag"
            r12.put(r13, r0)     // Catch:{ Exception -> 0x0115 }
            java.lang.String r0 = "data"
            r12.put(r0, r9)     // Catch:{ Exception -> 0x0115 }
            r11.put(r12)     // Catch:{ Exception -> 0x0115 }
        L_0x0115:
            java.lang.String r0 = "exitReason"
            java.lang.String r9 = java.lang.String.valueOf(r21)
            java.lang.String r11 = "value"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r11)
            com.inmobi.media.D5 r11 = r8.a     // Catch:{ Exception -> 0x0127 }
            org.json.JSONObject r11 = r11.a     // Catch:{ Exception -> 0x0127 }
            r11.put(r0, r9)     // Catch:{ Exception -> 0x0127 }
        L_0x0127:
            com.inmobi.media.D5 r0 = r8.a     // Catch:{ all -> 0x0150 }
            org.json.JSONObject r0 = r0.a     // Catch:{ all -> 0x0150 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r7)     // Catch:{ all -> 0x0150 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0150 }
            java.lang.String r9 = "{}"
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r9)     // Catch:{ all -> 0x0150 }
            if (r0 != 0) goto L_0x0152
            com.inmobi.media.D5 r0 = r8.a     // Catch:{ all -> 0x0150 }
            org.json.JSONArray r0 = r0.f4340b     // Catch:{ all -> 0x0150 }
            boolean r0 = com.inmobi.media.C6083y2.a((org.json.JSONArray) r0)     // Catch:{ all -> 0x0150 }
            if (r0 == 0) goto L_0x0145
            goto L_0x0152
        L_0x0145:
            java.util.concurrent.ScheduledExecutorService r0 = com.inmobi.media.M6.a     // Catch:{ all -> 0x0150 }
            com.inmobi.media.G5 r0 = new com.inmobi.media.G5     // Catch:{ all -> 0x0150 }
            r0.<init>(r8)     // Catch:{ all -> 0x0150 }
            com.inmobi.media.L6.a(r0)     // Catch:{ all -> 0x0150 }
            goto L_0x0152
        L_0x0150:
            r0 = move-exception
            goto L_0x0159
        L_0x0152:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0150 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x0150 }
            goto L_0x0161
        L_0x0159:
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
        L_0x0161:
            java.lang.Throwable r0 = kotlin.Result.m4394exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x008c
            com.inmobi.media.d2 r9 = new com.inmobi.media.d2     // Catch:{ all -> 0x01b8 }
            r9.<init>(r0)     // Catch:{ all -> 0x01b8 }
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d     // Catch:{ all -> 0x01b8 }
            r0.a((com.inmobi.media.C5777d2) r9)     // Catch:{ all -> 0x01b8 }
            java.util.concurrent.ScheduledExecutorService r0 = com.inmobi.media.M6.a     // Catch:{ all -> 0x0185 }
            com.inmobi.media.F5 r0 = new com.inmobi.media.F5     // Catch:{ all -> 0x0185 }
            r0.<init>(r8)     // Catch:{ all -> 0x0185 }
            java.lang.Object r0 = com.inmobi.media.L6.a(r0)     // Catch:{ all -> 0x0185 }
            kotlin.Result r0 = kotlin.Result.m4390boximpl(r0)     // Catch:{ all -> 0x0185 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x0185 }
            goto L_0x018e
        L_0x0185:
            r0 = move-exception
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)     // Catch:{ all -> 0x01b8 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x01b8 }
        L_0x018e:
            java.lang.Throwable r8 = kotlin.Result.m4394exceptionOrNullimpl(r0)     // Catch:{ all -> 0x01b8 }
            if (r8 != 0) goto L_0x0195
            goto L_0x01af
        L_0x0195:
            com.inmobi.media.d2 r0 = new com.inmobi.media.d2     // Catch:{ all -> 0x01a6 }
            r0.<init>(r8)     // Catch:{ all -> 0x01a6 }
            com.inmobi.media.g6 r8 = com.inmobi.media.C6058w5.d     // Catch:{ all -> 0x01a6 }
            r8.a((com.inmobi.media.C5777d2) r0)     // Catch:{ all -> 0x01a6 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x01a6 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x01a6 }
            goto L_0x01af
        L_0x01a6:
            r0 = move-exception
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)     // Catch:{ all -> 0x01b8 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x01b8 }
        L_0x01af:
            kotlin.Result r0 = kotlin.Result.m4390boximpl(r0)     // Catch:{ all -> 0x01b8 }
            kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x01b8 }
            goto L_0x008c
        L_0x01b8:
            r0 = move-exception
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            kotlin.Result.m4391constructorimpl(r0)
            goto L_0x008c
        L_0x01c2:
            r10 = r21
            goto L_0x008c
        L_0x01c6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.E5.a(com.inmobi.media.E5, long, java.lang.String, int, java.lang.String):void");
    }
}
