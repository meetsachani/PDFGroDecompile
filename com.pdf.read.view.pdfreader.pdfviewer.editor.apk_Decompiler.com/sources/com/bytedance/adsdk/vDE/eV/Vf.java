package com.bytedance.adsdk.vDE.eV;

class Vf {
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bytedance.adsdk.vDE.Eq.vDE.ID Is(android.util.JsonReader r20, com.bytedance.adsdk.vDE.bTR r21) throws java.io.IOException {
        /*
            java.lang.String r1 = "o"
            java.lang.String r2 = "d"
            r4 = 1
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r6 = 0
            r14 = r6
            r6 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
        L_0x0015:
            boolean r17 = r20.hasNext()
            if (r17 == 0) goto L_0x0169
            java.lang.String r0 = r20.nextName()
            r0.getClass()
            int r18 = r0.hashCode()
            switch(r18) {
                case 99: goto L_0x0081;
                case 100: goto L_0x0078;
                case 111: goto L_0x006f;
                case 119: goto L_0x0064;
                case 3324: goto L_0x0059;
                case 3447: goto L_0x004e;
                case 3454: goto L_0x0043;
                case 3487: goto L_0x0038;
                case 3519: goto L_0x002c;
                default: goto L_0x0029;
            }
        L_0x0029:
            r0 = -1
            goto L_0x008b
        L_0x002c:
            java.lang.String r3 = "nm"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0035
            goto L_0x0029
        L_0x0035:
            r0 = 8
            goto L_0x008b
        L_0x0038:
            java.lang.String r3 = "ml"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0041
            goto L_0x0029
        L_0x0041:
            r0 = 7
            goto L_0x008b
        L_0x0043:
            java.lang.String r3 = "lj"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x004c
            goto L_0x0029
        L_0x004c:
            r0 = 6
            goto L_0x008b
        L_0x004e:
            java.lang.String r3 = "lc"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0057
            goto L_0x0029
        L_0x0057:
            r0 = 5
            goto L_0x008b
        L_0x0059:
            java.lang.String r3 = "hd"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0062
            goto L_0x0029
        L_0x0062:
            r0 = 4
            goto L_0x008b
        L_0x0064:
            java.lang.String r3 = "w"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x006d
            goto L_0x0029
        L_0x006d:
            r0 = 3
            goto L_0x008b
        L_0x006f:
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0076
            goto L_0x0029
        L_0x0076:
            r0 = 2
            goto L_0x008b
        L_0x0078:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x007f
            goto L_0x0029
        L_0x007f:
            r0 = r4
            goto L_0x008b
        L_0x0081:
            java.lang.String r3 = "c"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x008a
            goto L_0x0029
        L_0x008a:
            r0 = 0
        L_0x008b:
            switch(r0) {
                case 0: goto L_0x015f;
                case 1: goto L_0x00d4;
                case 2: goto L_0x00cd;
                case 3: goto L_0x00c6;
                case 4: goto L_0x00bf;
                case 5: goto L_0x00b2;
                case 6: goto L_0x00a5;
                case 7: goto L_0x009c;
                case 8: goto L_0x0096;
                default: goto L_0x008e;
            }
        L_0x008e:
            r20.skipValue()
            r0 = r21
            r3 = r6
        L_0x0094:
            r5 = 0
            goto L_0x00a2
        L_0x0096:
            java.lang.String r6 = r20.nextString()
            goto L_0x0015
        L_0x009c:
            r3 = r6
            double r5 = r20.nextDouble()
            float r14 = (float) r5
        L_0x00a2:
            r6 = r3
            goto L_0x0015
        L_0x00a5:
            r3 = r6
            com.bytedance.adsdk.vDE.Eq.vDE.ID$vDE[] r5 = com.bytedance.adsdk.vDE.Eq.vDE.ID.vDE.values()
            int r6 = r20.nextInt()
            int r6 = r6 - r4
            r13 = r5[r6]
            goto L_0x00a2
        L_0x00b2:
            r3 = r6
            com.bytedance.adsdk.vDE.Eq.vDE.ID$Is[] r5 = com.bytedance.adsdk.vDE.Eq.vDE.ID.Is.values()
            int r6 = r20.nextInt()
            int r6 = r6 - r4
            r12 = r5[r6]
            goto L_0x00a2
        L_0x00bf:
            r3 = r6
            boolean r15 = r20.nextBoolean()
            goto L_0x0015
        L_0x00c6:
            r3 = r6
            com.bytedance.adsdk.vDE.Eq.Is.vDE r11 = com.bytedance.adsdk.vDE.eV.EM.Is(r20, r21)
            goto L_0x0015
        L_0x00cd:
            r3 = r6
            com.bytedance.adsdk.vDE.Eq.Is.EM r16 = com.bytedance.adsdk.vDE.eV.EM.vDE(r20, r21)
            goto L_0x0015
        L_0x00d4:
            r3 = r6
            r20.beginArray()
        L_0x00d8:
            boolean r5 = r20.hasNext()
            if (r5 == 0) goto L_0x014a
            r20.beginObject()
            r5 = 0
            r6 = 0
        L_0x00e3:
            boolean r19 = r20.hasNext()
            if (r19 == 0) goto L_0x010e
            java.lang.String r0 = r20.nextName()
            r0.getClass()
            java.lang.String r7 = "n"
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L_0x0109
            java.lang.String r7 = "v"
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto L_0x0104
            r20.skipValue()
            goto L_0x00e3
        L_0x0104:
            com.bytedance.adsdk.vDE.Eq.Is.vDE r5 = com.bytedance.adsdk.vDE.eV.EM.Is(r20, r21)
            goto L_0x00e3
        L_0x0109:
            java.lang.String r6 = r20.nextString()
            goto L_0x00e3
        L_0x010e:
            r20.endObject()
            r6.getClass()
            int r0 = r6.hashCode()
            switch(r0) {
                case 100: goto L_0x0131;
                case 103: goto L_0x0126;
                case 111: goto L_0x011d;
                default: goto L_0x011b;
            }
        L_0x011b:
            r0 = -1
            goto L_0x0139
        L_0x011d:
            boolean r0 = r6.equals(r1)
            if (r0 != 0) goto L_0x0124
            goto L_0x011b
        L_0x0124:
            r0 = 2
            goto L_0x0139
        L_0x0126:
            java.lang.String r0 = "g"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L_0x012f
            goto L_0x011b
        L_0x012f:
            r0 = r4
            goto L_0x0139
        L_0x0131:
            boolean r0 = r6.equals(r2)
            if (r0 != 0) goto L_0x0138
            goto L_0x011b
        L_0x0138:
            r0 = 0
        L_0x0139:
            switch(r0) {
                case 0: goto L_0x0141;
                case 1: goto L_0x0141;
                case 2: goto L_0x013f;
                default: goto L_0x013c;
            }
        L_0x013c:
            r0 = r21
            goto L_0x00d8
        L_0x013f:
            r9 = r5
            goto L_0x00d8
        L_0x0141:
            r0 = r21
            r0.Is((boolean) r4)
            r8.add(r5)
            goto L_0x00d8
        L_0x014a:
            r0 = r21
            r20.endArray()
            int r5 = r8.size()
            if (r5 != r4) goto L_0x0094
            r5 = 0
            java.lang.Object r6 = r8.get(r5)
            r8.add(r6)
            goto L_0x00a2
        L_0x015f:
            r0 = r21
            r3 = r6
            r5 = 0
            com.bytedance.adsdk.vDE.Eq.Is.Is r10 = com.bytedance.adsdk.vDE.eV.EM.bTR(r20, r21)
            goto L_0x0015
        L_0x0169:
            r3 = r6
            if (r16 != 0) goto L_0x0181
            com.bytedance.adsdk.vDE.Eq.Is.EM r0 = new com.bytedance.adsdk.vDE.Eq.Is.EM
            com.bytedance.adsdk.vDE.bTR.Is r1 = new com.bytedance.adsdk.vDE.bTR.Is
            r2 = 100
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.<init>(r2)
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r0.<init>(r1)
            goto L_0x0183
        L_0x0181:
            r0 = r16
        L_0x0183:
            com.bytedance.adsdk.vDE.Eq.vDE.ID r1 = new com.bytedance.adsdk.vDE.Eq.vDE.ID
            r5 = r1
            r6 = r3
            r7 = r9
            r9 = r10
            r10 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.Vf.Is(android.util.JsonReader, com.bytedance.adsdk.vDE.bTR):com.bytedance.adsdk.vDE.Eq.vDE.ID");
    }
}
