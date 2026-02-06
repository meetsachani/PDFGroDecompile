package com.bytedance.adsdk.vDE.eV;

class YWK {
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bytedance.adsdk.vDE.Eq.vDE.eV Is(android.util.JsonReader r16, com.bytedance.adsdk.vDE.bTR r17) throws java.io.IOException {
        /*
            r0 = -1
            r1 = 1
            android.graphics.Path$FillType r2 = android.graphics.Path.FillType.WINDING
            r3 = 0
            r4 = 0
            r8 = r2
            r6 = r3
            r7 = r6
            r9 = r7
            r11 = r9
            r12 = r11
            r15 = r4
        L_0x000d:
            boolean r2 = r16.hasNext()
            if (r2 == 0) goto L_0x00fa
            java.lang.String r2 = r16.nextName()
            r2.getClass()
            int r5 = r2.hashCode()
            switch(r5) {
                case 101: goto L_0x0071;
                case 103: goto L_0x0066;
                case 111: goto L_0x005b;
                case 114: goto L_0x0050;
                case 115: goto L_0x0045;
                case 116: goto L_0x003a;
                case 3324: goto L_0x002f;
                case 3519: goto L_0x0024;
                default: goto L_0x0021;
            }
        L_0x0021:
            r2 = r0
            goto L_0x007b
        L_0x0024:
            java.lang.String r5 = "nm"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x002d
            goto L_0x0021
        L_0x002d:
            r2 = 7
            goto L_0x007b
        L_0x002f:
            java.lang.String r5 = "hd"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x0038
            goto L_0x0021
        L_0x0038:
            r2 = 6
            goto L_0x007b
        L_0x003a:
            java.lang.String r5 = "t"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x0043
            goto L_0x0021
        L_0x0043:
            r2 = 5
            goto L_0x007b
        L_0x0045:
            java.lang.String r5 = "s"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x004e
            goto L_0x0021
        L_0x004e:
            r2 = 4
            goto L_0x007b
        L_0x0050:
            java.lang.String r5 = "r"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x0059
            goto L_0x0021
        L_0x0059:
            r2 = 3
            goto L_0x007b
        L_0x005b:
            java.lang.String r5 = "o"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x0064
            goto L_0x0021
        L_0x0064:
            r2 = 2
            goto L_0x007b
        L_0x0066:
            java.lang.String r5 = "g"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x006f
            goto L_0x0021
        L_0x006f:
            r2 = r1
            goto L_0x007b
        L_0x0071:
            java.lang.String r5 = "e"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x007a
            goto L_0x0021
        L_0x007a:
            r2 = r4
        L_0x007b:
            switch(r2) {
                case 0: goto L_0x00f0;
                case 1: goto L_0x00b4;
                case 2: goto L_0x00ae;
                case 3: goto L_0x00a0;
                case 4: goto L_0x009a;
                case 5: goto L_0x008c;
                case 6: goto L_0x0087;
                case 7: goto L_0x0082;
                default: goto L_0x007e;
            }
        L_0x007e:
            r16.skipValue()
            goto L_0x000d
        L_0x0082:
            java.lang.String r6 = r16.nextString()
            goto L_0x000d
        L_0x0087:
            boolean r15 = r16.nextBoolean()
            goto L_0x000d
        L_0x008c:
            int r2 = r16.nextInt()
            if (r2 != r1) goto L_0x0097
            com.bytedance.adsdk.vDE.Eq.vDE.bTR r2 = com.bytedance.adsdk.vDE.Eq.vDE.bTR.LINEAR
        L_0x0094:
            r7 = r2
            goto L_0x000d
        L_0x0097:
            com.bytedance.adsdk.vDE.Eq.vDE.bTR r2 = com.bytedance.adsdk.vDE.Eq.vDE.bTR.RADIAL
            goto L_0x0094
        L_0x009a:
            com.bytedance.adsdk.vDE.Eq.Is.rJU r11 = com.bytedance.adsdk.vDE.eV.EM.Eq(r16, r17)
            goto L_0x000d
        L_0x00a0:
            int r2 = r16.nextInt()
            if (r2 != r1) goto L_0x00ab
            android.graphics.Path$FillType r2 = android.graphics.Path.FillType.WINDING
        L_0x00a8:
            r8 = r2
            goto L_0x000d
        L_0x00ab:
            android.graphics.Path$FillType r2 = android.graphics.Path.FillType.EVEN_ODD
            goto L_0x00a8
        L_0x00ae:
            com.bytedance.adsdk.vDE.Eq.Is.EM r3 = com.bytedance.adsdk.vDE.eV.EM.vDE(r16, r17)
            goto L_0x000d
        L_0x00b4:
            r16.beginObject()
            r2 = r0
        L_0x00b8:
            boolean r5 = r16.hasNext()
            if (r5 == 0) goto L_0x00e7
            java.lang.String r5 = r16.nextName()
            r5.getClass()
            java.lang.String r10 = "k"
            boolean r10 = r5.equals(r10)
            if (r10 != 0) goto L_0x00de
            java.lang.String r10 = "p"
            boolean r5 = r5.equals(r10)
            if (r5 != 0) goto L_0x00d9
            r16.skipValue()
            goto L_0x00b8
        L_0x00d9:
            int r2 = r16.nextInt()
            goto L_0x00b8
        L_0x00de:
            r5 = r16
            r10 = r17
            com.bytedance.adsdk.vDE.Eq.Is.Eq r9 = com.bytedance.adsdk.vDE.eV.EM.Is((android.util.JsonReader) r5, (com.bytedance.adsdk.vDE.bTR) r10, (int) r2)
            goto L_0x00b8
        L_0x00e7:
            r5 = r16
            r10 = r17
            r16.endObject()
            goto L_0x000d
        L_0x00f0:
            r5 = r16
            r10 = r17
            com.bytedance.adsdk.vDE.Eq.Is.rJU r12 = com.bytedance.adsdk.vDE.eV.EM.Eq(r16, r17)
            goto L_0x000d
        L_0x00fa:
            if (r3 != 0) goto L_0x0112
            com.bytedance.adsdk.vDE.Eq.Is.EM r0 = new com.bytedance.adsdk.vDE.Eq.Is.EM
            com.bytedance.adsdk.vDE.bTR.Is r1 = new com.bytedance.adsdk.vDE.bTR.Is
            r2 = 100
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.<init>(r2)
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r0.<init>(r1)
            r10 = r0
            goto L_0x0113
        L_0x0112:
            r10 = r3
        L_0x0113:
            com.bytedance.adsdk.vDE.Eq.vDE.eV r0 = new com.bytedance.adsdk.vDE.Eq.vDE.eV
            r13 = 0
            r14 = 0
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.YWK.Is(android.util.JsonReader, com.bytedance.adsdk.vDE.bTR):com.bytedance.adsdk.vDE.Eq.vDE.eV");
    }
}
