package oOOO0O0O.oO00ooO;

/* renamed from: oOOO0O0O.oO00ooO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7542Wja3o2vx62 implements C7541HISPj7KHQ7 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C7542Wja3o2vx62(int i) {
        this.HISPj7KHQ7 = i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:63:0x0137  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(com.zendesk.logger.Logger$Priority r6, java.lang.String r7, java.lang.String r8, java.lang.Exception r9) {
        /*
            r5 = this;
            int r0 = r5.HISPj7KHQ7
            switch(r0) {
                case 0: goto L_0x0078;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 100
            r0.<init>(r1)
            java.lang.String r1 = "["
            r0.append(r1)
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r2 = "yyyy-MM-dd'T'HH:mm:ss'Z'"
            java.util.Locale r3 = java.util.Locale.US
            r1.<init>(r2, r3)
            java.util.Date r2 = new java.util.Date
            r2.<init>()
            java.lang.String r1 = r1.format(r2)
            r0.append(r1)
            java.lang.String r1 = "] "
            r0.append(r1)
            if (r6 != 0) goto L_0x002f
            com.zendesk.logger.Logger$Priority r6 = com.zendesk.logger.Logger$Priority.INFO
        L_0x002f:
            int r6 = r6.priority
            r1 = 2
            if (r6 == r1) goto L_0x0051
            r1 = 3
            if (r6 == r1) goto L_0x004e
            r1 = 5
            if (r6 == r1) goto L_0x004b
            r1 = 6
            if (r6 == r1) goto L_0x0048
            r1 = 7
            if (r6 == r1) goto L_0x0045
            r6 = 73
            goto L_0x0053
        L_0x0045:
            r6 = 65
            goto L_0x0053
        L_0x0048:
            r6 = 69
            goto L_0x0053
        L_0x004b:
            r6 = 87
            goto L_0x0053
        L_0x004e:
            r6 = 68
            goto L_0x0053
        L_0x0051:
            r6 = 86
        L_0x0053:
            r0.append(r6)
            java.lang.String r6 = "/"
            r0.append(r6)
            boolean r6 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7(r7)
            if (r6 == 0) goto L_0x0062
            goto L_0x0064
        L_0x0062:
            java.lang.String r7 = "UNKNOWN"
        L_0x0064:
            java.lang.String r6 = ": "
            oOOO0O0O.OoooOoo.C0810OooO0o.OooOOoo(r0, r7, r6, r8)
            java.io.PrintStream r6 = java.lang.System.out
            java.lang.String r7 = r0.toString()
            r6.println(r7)
            if (r9 == 0) goto L_0x0077
            r9.printStackTrace(r6)
        L_0x0077:
            return
        L_0x0078:
            boolean r0 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.eyd3OXAZgV(r7)
            r1 = 0
            if (r0 == 0) goto L_0x0082
            java.lang.String r0 = "Zendesk"
            goto L_0x0090
        L_0x0082:
            int r0 = r7.length()
            r2 = 23
            if (r0 <= r2) goto L_0x008f
            java.lang.String r0 = r7.substring(r1, r2)
            goto L_0x0090
        L_0x008f:
            r0 = r7
        L_0x0090:
            boolean r2 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7(r7)
            if (r2 == 0) goto L_0x00d8
            java.lang.String r2 = "Provider"
            boolean r2 = r7.endsWith(r2)
            if (r2 != 0) goto L_0x00a6
            java.lang.String r2 = "Service"
            boolean r7 = r7.endsWith(r2)
            if (r7 == 0) goto L_0x00d8
        L_0x00a6:
            com.zendesk.logger.Logger$Priority r7 = com.zendesk.logger.Logger$Priority.ERROR
            if (r7 != r6) goto L_0x00d8
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.lang.String r3 = "yyyy-MM-dd'T'HH:mm:ss'Z'"
            java.util.Locale r4 = java.util.Locale.US
            r2.<init>(r3, r4)
            java.util.TimeZone r3 = oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.UTC_TIMEZONE
            r2.setTimeZone(r3)
            int r7 = r7.priority
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Time in UTC: "
            r3.<init>(r4)
            java.util.Date r4 = new java.util.Date
            r4.<init>()
            java.lang.String r2 = r2.format(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            android.util.Log.println(r7, r0, r2)
        L_0x00d8:
            if (r9 == 0) goto L_0x00ee
            java.lang.StringBuilder r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r8)
            java.lang.String r8 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7
            r7.append(r8)
            java.lang.String r8 = android.util.Log.getStackTraceString(r9)
            r7.append(r8)
            java.lang.String r8 = r7.toString()
        L_0x00ee:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            boolean r9 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7(r8)
            if (r9 != 0) goto L_0x00ff
            java.lang.String r8 = ""
        L_0x00fb:
            r7.add(r8)
            goto L_0x012d
        L_0x00ff:
            int r9 = r8.length()
            r2 = 4000(0xfa0, float:5.605E-42)
            if (r9 >= r2) goto L_0x0108
            goto L_0x00fb
        L_0x0108:
            int r9 = r8.length()
        L_0x010c:
            if (r1 >= r9) goto L_0x012d
            java.lang.String r2 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7
            int r2 = r8.indexOf(r2, r1)
            r3 = -1
            if (r2 == r3) goto L_0x0118
            goto L_0x0119
        L_0x0118:
            r2 = r9
        L_0x0119:
            int r3 = r1 + 4000
            int r3 = java.lang.Math.min(r2, r3)
            java.lang.String r1 = r8.substring(r1, r3)
            r7.add(r1)
            if (r3 < r2) goto L_0x012b
            int r1 = r3 + 1
            goto L_0x010c
        L_0x012b:
            r1 = r3
            goto L_0x0119
        L_0x012d:
            java.util.Iterator r7 = r7.iterator()
        L_0x0131:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x014e
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            if (r6 != 0) goto L_0x0146
            com.zendesk.logger.Logger$Priority r9 = com.zendesk.logger.Logger$Priority.INFO
            int r9 = r9.priority
            goto L_0x014a
        L_0x0146:
            int r9 = r6.priority
        L_0x014a:
            android.util.Log.println(r9, r0, r8)
            goto L_0x0131
        L_0x014e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooO.C7542Wja3o2vx62.HISPj7KHQ7(com.zendesk.logger.Logger$Priority, java.lang.String, java.lang.String, java.lang.Exception):void");
    }
}
