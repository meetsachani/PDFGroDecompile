package com.bytedance.adsdk.vDE.eV;

class uQ {
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00d9, code lost:
        r9 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x01e2, code lost:
        r5 = r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bytedance.adsdk.vDE.Eq.vDE.rJU Is(android.util.JsonReader r25, com.bytedance.adsdk.vDE.bTR r26) throws java.io.IOException {
        /*
            r0 = r26
            java.lang.String r1 = "o"
            java.lang.String r2 = "g"
            java.lang.String r3 = "d"
            r5 = 1
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            r7 = 0
            r17 = r7
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
        L_0x0020:
            boolean r21 = r25.hasNext()
            if (r21 == 0) goto L_0x01e5
            java.lang.String r4 = r25.nextName()
            r4.getClass()
            int r22 = r4.hashCode()
            switch(r22) {
                case 100: goto L_0x00b3;
                case 101: goto L_0x00a8;
                case 103: goto L_0x009f;
                case 111: goto L_0x0096;
                case 115: goto L_0x008b;
                case 116: goto L_0x0080;
                case 119: goto L_0x0075;
                case 3324: goto L_0x006a;
                case 3447: goto L_0x005e;
                case 3454: goto L_0x0051;
                case 3487: goto L_0x0044;
                case 3519: goto L_0x0037;
                default: goto L_0x0034;
            }
        L_0x0034:
            r4 = -1
            goto L_0x00bc
        L_0x0037:
            java.lang.String r6 = "nm"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x0040
            goto L_0x0034
        L_0x0040:
            r4 = 11
            goto L_0x00bc
        L_0x0044:
            java.lang.String r6 = "ml"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x004d
            goto L_0x0034
        L_0x004d:
            r4 = 10
            goto L_0x00bc
        L_0x0051:
            java.lang.String r6 = "lj"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x005a
            goto L_0x0034
        L_0x005a:
            r4 = 9
            goto L_0x00bc
        L_0x005e:
            java.lang.String r6 = "lc"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x0067
            goto L_0x0034
        L_0x0067:
            r4 = 8
            goto L_0x00bc
        L_0x006a:
            java.lang.String r6 = "hd"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x0073
            goto L_0x0034
        L_0x0073:
            r4 = 7
            goto L_0x00bc
        L_0x0075:
            java.lang.String r6 = "w"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x007e
            goto L_0x0034
        L_0x007e:
            r4 = 6
            goto L_0x00bc
        L_0x0080:
            java.lang.String r6 = "t"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x0089
            goto L_0x0034
        L_0x0089:
            r4 = 5
            goto L_0x00bc
        L_0x008b:
            java.lang.String r6 = "s"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x0094
            goto L_0x0034
        L_0x0094:
            r4 = 4
            goto L_0x00bc
        L_0x0096:
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x009d
            goto L_0x0034
        L_0x009d:
            r4 = 3
            goto L_0x00bc
        L_0x009f:
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x00a6
            goto L_0x0034
        L_0x00a6:
            r4 = 2
            goto L_0x00bc
        L_0x00a8:
            java.lang.String r6 = "e"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x00b1
            goto L_0x0034
        L_0x00b1:
            r4 = r5
            goto L_0x00bc
        L_0x00b3:
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L_0x00bb
            goto L_0x0034
        L_0x00bb:
            r4 = 0
        L_0x00bc:
            switch(r4) {
                case 0: goto L_0x016d;
                case 1: goto L_0x0163;
                case 2: goto L_0x0129;
                case 3: goto L_0x0121;
                case 4: goto L_0x0119;
                case 5: goto L_0x010b;
                case 6: goto L_0x0103;
                case 7: goto L_0x00fb;
                case 8: goto L_0x00ec;
                case 9: goto L_0x00dd;
                case 10: goto L_0x00d0;
                case 11: goto L_0x00ca;
                default: goto L_0x00bf;
            }
        L_0x00bf:
            r25.skipValue()
            r8 = r25
            r4 = r5
            r23 = r9
        L_0x00c7:
            r5 = 0
            goto L_0x01e2
        L_0x00ca:
            java.lang.String r7 = r25.nextString()
            goto L_0x0020
        L_0x00d0:
            r23 = r9
            double r8 = r25.nextDouble()
            float r6 = (float) r8
            r17 = r6
        L_0x00d9:
            r9 = r23
            goto L_0x0020
        L_0x00dd:
            r23 = r9
            com.bytedance.adsdk.vDE.Eq.vDE.ID$vDE[] r6 = com.bytedance.adsdk.vDE.Eq.vDE.ID.vDE.values()
            int r8 = r25.nextInt()
            int r8 = r8 - r5
            r16 = r6[r8]
            goto L_0x0020
        L_0x00ec:
            r23 = r9
            com.bytedance.adsdk.vDE.Eq.vDE.ID$Is[] r6 = com.bytedance.adsdk.vDE.Eq.vDE.ID.Is.values()
            int r8 = r25.nextInt()
            int r8 = r8 - r5
            r14 = r6[r8]
            goto L_0x0020
        L_0x00fb:
            r23 = r9
            boolean r19 = r25.nextBoolean()
            goto L_0x0020
        L_0x0103:
            r23 = r9
            com.bytedance.adsdk.vDE.Eq.Is.vDE r13 = com.bytedance.adsdk.vDE.eV.EM.Is(r25, r26)
            goto L_0x0020
        L_0x010b:
            int r6 = r25.nextInt()
            if (r6 != r5) goto L_0x0116
            com.bytedance.adsdk.vDE.Eq.vDE.bTR r6 = com.bytedance.adsdk.vDE.Eq.vDE.bTR.LINEAR
        L_0x0113:
            r9 = r6
            goto L_0x0020
        L_0x0116:
            com.bytedance.adsdk.vDE.Eq.vDE.bTR r6 = com.bytedance.adsdk.vDE.Eq.vDE.bTR.RADIAL
            goto L_0x0113
        L_0x0119:
            r23 = r9
            com.bytedance.adsdk.vDE.Eq.Is.rJU r11 = com.bytedance.adsdk.vDE.eV.EM.Eq(r25, r26)
            goto L_0x0020
        L_0x0121:
            r23 = r9
            com.bytedance.adsdk.vDE.Eq.Is.EM r20 = com.bytedance.adsdk.vDE.eV.EM.vDE(r25, r26)
            goto L_0x0020
        L_0x0129:
            r23 = r9
            r25.beginObject()
            r6 = -1
        L_0x012f:
            boolean r8 = r25.hasNext()
            if (r8 == 0) goto L_0x015c
            java.lang.String r8 = r25.nextName()
            r8.getClass()
            java.lang.String r9 = "k"
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x0155
            java.lang.String r9 = "p"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x0150
            r25.skipValue()
            goto L_0x012f
        L_0x0150:
            int r6 = r25.nextInt()
            goto L_0x012f
        L_0x0155:
            r8 = r25
            com.bytedance.adsdk.vDE.Eq.Is.Eq r10 = com.bytedance.adsdk.vDE.eV.EM.Is((android.util.JsonReader) r8, (com.bytedance.adsdk.vDE.bTR) r0, (int) r6)
            goto L_0x012f
        L_0x015c:
            r8 = r25
            r25.endObject()
            goto L_0x00d9
        L_0x0163:
            r8 = r25
            r23 = r9
            com.bytedance.adsdk.vDE.Eq.Is.rJU r12 = com.bytedance.adsdk.vDE.eV.EM.Eq(r25, r26)
            goto L_0x0020
        L_0x016d:
            r8 = r25
            r23 = r9
            r25.beginArray()
        L_0x0174:
            boolean r6 = r25.hasNext()
            if (r6 == 0) goto L_0x01d0
            r25.beginObject()
            r6 = 0
            r9 = 0
        L_0x017f:
            boolean r24 = r25.hasNext()
            if (r24 == 0) goto L_0x01ab
            java.lang.String r4 = r25.nextName()
            r4.getClass()
            java.lang.String r5 = "n"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x01a6
            java.lang.String r5 = "v"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x01a1
            r25.skipValue()
        L_0x019f:
            r5 = 1
            goto L_0x017f
        L_0x01a1:
            com.bytedance.adsdk.vDE.Eq.Is.vDE r6 = com.bytedance.adsdk.vDE.eV.EM.Is(r25, r26)
            goto L_0x019f
        L_0x01a6:
            java.lang.String r9 = r25.nextString()
            goto L_0x019f
        L_0x01ab:
            r25.endObject()
            boolean r4 = r9.equals(r1)
            if (r4 == 0) goto L_0x01b8
            r18 = r6
            r5 = 1
            goto L_0x0174
        L_0x01b8:
            boolean r4 = r9.equals(r3)
            if (r4 != 0) goto L_0x01c4
            boolean r4 = r9.equals(r2)
            if (r4 == 0) goto L_0x01c6
        L_0x01c4:
            r4 = 1
            goto L_0x01c8
        L_0x01c6:
            r4 = 1
            goto L_0x01ce
        L_0x01c8:
            r0.Is((boolean) r4)
            r15.add(r6)
        L_0x01ce:
            r5 = r4
            goto L_0x0174
        L_0x01d0:
            r4 = r5
            r25.endArray()
            int r5 = r15.size()
            if (r5 != r4) goto L_0x00c7
            r5 = 0
            java.lang.Object r6 = r15.get(r5)
            r15.add(r6)
        L_0x01e2:
            r5 = r4
            goto L_0x00d9
        L_0x01e5:
            r23 = r9
            if (r20 != 0) goto L_0x01fe
            com.bytedance.adsdk.vDE.Eq.Is.EM r0 = new com.bytedance.adsdk.vDE.Eq.Is.EM
            com.bytedance.adsdk.vDE.bTR.Is r1 = new com.bytedance.adsdk.vDE.bTR.Is
            r2 = 100
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.<init>(r2)
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r0.<init>(r1)
            goto L_0x0200
        L_0x01fe:
            r0 = r20
        L_0x0200:
            com.bytedance.adsdk.vDE.Eq.vDE.rJU r1 = new com.bytedance.adsdk.vDE.Eq.vDE.rJU
            r6 = r1
            r8 = r23
            r9 = r10
            r10 = r0
            r0 = r15
            r15 = r16
            r16 = r17
            r17 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.uQ.Is(android.util.JsonReader, com.bytedance.adsdk.vDE.bTR):com.bytedance.adsdk.vDE.Eq.vDE.rJU");
    }
}
