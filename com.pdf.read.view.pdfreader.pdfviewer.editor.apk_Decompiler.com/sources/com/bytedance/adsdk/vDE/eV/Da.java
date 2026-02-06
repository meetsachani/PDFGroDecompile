package com.bytedance.adsdk.vDE.eV;

class Da {
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00cb, code lost:
        if (r2.equals("gf") == false) goto L_0x003d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bytedance.adsdk.vDE.Eq.vDE.Eq Is(android.util.JsonReader r6, com.bytedance.adsdk.vDE.bTR r7) throws java.io.IOException {
        /*
            r6.beginObject()
            r0 = 2
            r1 = r0
        L_0x0005:
            boolean r2 = r6.hasNext()
            r3 = 0
            if (r2 == 0) goto L_0x0031
            java.lang.String r2 = r6.nextName()
            r2.getClass()
            java.lang.String r4 = "d"
            boolean r4 = r2.equals(r4)
            if (r4 != 0) goto L_0x002c
            java.lang.String r4 = "ty"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0027
            r6.skipValue()
            goto L_0x0005
        L_0x0027:
            java.lang.String r2 = r6.nextString()
            goto L_0x0032
        L_0x002c:
            int r1 = r6.nextInt()
            goto L_0x0005
        L_0x0031:
            r2 = r3
        L_0x0032:
            if (r2 != 0) goto L_0x0035
            return r3
        L_0x0035:
            r4 = -1
            int r5 = r2.hashCode()
            switch(r5) {
                case 3239: goto L_0x00db;
                case 3270: goto L_0x00cf;
                case 3295: goto L_0x00c5;
                case 3307: goto L_0x00b9;
                case 3308: goto L_0x00ae;
                case 3488: goto L_0x00a3;
                case 3633: goto L_0x0098;
                case 3634: goto L_0x008d;
                case 3646: goto L_0x0081;
                case 3669: goto L_0x0074;
                case 3679: goto L_0x0067;
                case 3681: goto L_0x005a;
                case 3705: goto L_0x004d;
                case 3710: goto L_0x0040;
                default: goto L_0x003d;
            }
        L_0x003d:
            r0 = r4
            goto L_0x00e6
        L_0x0040:
            java.lang.String r0 = "tr"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0049
            goto L_0x003d
        L_0x0049:
            r0 = 13
            goto L_0x00e6
        L_0x004d:
            java.lang.String r0 = "tm"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0056
            goto L_0x003d
        L_0x0056:
            r0 = 12
            goto L_0x00e6
        L_0x005a:
            java.lang.String r0 = "st"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0063
            goto L_0x003d
        L_0x0063:
            r0 = 11
            goto L_0x00e6
        L_0x0067:
            java.lang.String r0 = "sr"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0070
            goto L_0x003d
        L_0x0070:
            r0 = 10
            goto L_0x00e6
        L_0x0074:
            java.lang.String r0 = "sh"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x007d
            goto L_0x003d
        L_0x007d:
            r0 = 9
            goto L_0x00e6
        L_0x0081:
            java.lang.String r0 = "rp"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x008a
            goto L_0x003d
        L_0x008a:
            r0 = 8
            goto L_0x00e6
        L_0x008d:
            java.lang.String r0 = "rd"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x0096
            goto L_0x003d
        L_0x0096:
            r0 = 7
            goto L_0x00e6
        L_0x0098:
            java.lang.String r0 = "rc"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00a1
            goto L_0x003d
        L_0x00a1:
            r0 = 6
            goto L_0x00e6
        L_0x00a3:
            java.lang.String r0 = "mm"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00ac
            goto L_0x003d
        L_0x00ac:
            r0 = 5
            goto L_0x00e6
        L_0x00ae:
            java.lang.String r0 = "gs"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00b7
            goto L_0x003d
        L_0x00b7:
            r0 = 4
            goto L_0x00e6
        L_0x00b9:
            java.lang.String r0 = "gr"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00c3
            goto L_0x003d
        L_0x00c3:
            r0 = 3
            goto L_0x00e6
        L_0x00c5:
            java.lang.String r5 = "gf"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x00e6
            goto L_0x003d
        L_0x00cf:
            java.lang.String r0 = "fl"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00d9
            goto L_0x003d
        L_0x00d9:
            r0 = 1
            goto L_0x00e6
        L_0x00db:
            java.lang.String r0 = "el"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L_0x00e5
            goto L_0x003d
        L_0x00e5:
            r0 = 0
        L_0x00e6:
            switch(r0) {
                case 0: goto L_0x0130;
                case 1: goto L_0x012b;
                case 2: goto L_0x0126;
                case 3: goto L_0x0121;
                case 4: goto L_0x011c;
                case 5: goto L_0x0112;
                case 6: goto L_0x010d;
                case 7: goto L_0x0108;
                case 8: goto L_0x0103;
                case 9: goto L_0x00fe;
                case 10: goto L_0x00f9;
                case 11: goto L_0x00f4;
                case 12: goto L_0x00ef;
                case 13: goto L_0x00ea;
                default: goto L_0x00e9;
            }
        L_0x00e9:
            goto L_0x0134
        L_0x00ea:
            com.bytedance.adsdk.vDE.Eq.Is.eAq r3 = com.bytedance.adsdk.vDE.eV.Eq.Is(r6, r7)
            goto L_0x0134
        L_0x00ef:
            com.bytedance.adsdk.vDE.Eq.vDE.Dv r3 = com.bytedance.adsdk.vDE.eV.Ki.Is(r6, r7)
            goto L_0x0134
        L_0x00f4:
            com.bytedance.adsdk.vDE.Eq.vDE.ID r3 = com.bytedance.adsdk.vDE.eV.Vf.Is(r6, r7)
            goto L_0x0134
        L_0x00f9:
            com.bytedance.adsdk.vDE.Eq.vDE.nO r3 = com.bytedance.adsdk.vDE.eV.aW.Is(r6, r7, r1)
            goto L_0x0134
        L_0x00fe:
            com.bytedance.adsdk.vDE.Eq.vDE.uQ r3 = com.bytedance.adsdk.vDE.eV.Ayh.Is(r6, r7)
            goto L_0x0134
        L_0x0103:
            com.bytedance.adsdk.vDE.Eq.vDE.eAq r3 = com.bytedance.adsdk.vDE.eV.by.Is(r6, r7)
            goto L_0x0134
        L_0x0108:
            com.bytedance.adsdk.vDE.Eq.vDE.vZ r3 = com.bytedance.adsdk.vDE.eV.Tf.Is(r6, r7)
            goto L_0x0134
        L_0x010d:
            com.bytedance.adsdk.vDE.Eq.vDE.PLq r3 = com.bytedance.adsdk.vDE.eV.vW.Is(r6, r7)
            goto L_0x0134
        L_0x0112:
            com.bytedance.adsdk.vDE.Eq.vDE.VH r3 = com.bytedance.adsdk.vDE.eV.DaZ.Is(r6)
            java.lang.String r0 = "Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove()."
            r7.Is((java.lang.String) r0)
            goto L_0x0134
        L_0x011c:
            com.bytedance.adsdk.vDE.Eq.vDE.rJU r3 = com.bytedance.adsdk.vDE.eV.uQ.Is(r6, r7)
            goto L_0x0134
        L_0x0121:
            com.bytedance.adsdk.vDE.Eq.vDE.YWK r3 = com.bytedance.adsdk.vDE.eV.sp.Is(r6, r7)
            goto L_0x0134
        L_0x0126:
            com.bytedance.adsdk.vDE.Eq.vDE.eV r3 = com.bytedance.adsdk.vDE.eV.YWK.Is(r6, r7)
            goto L_0x0134
        L_0x012b:
            com.bytedance.adsdk.vDE.Eq.vDE.sWS r3 = com.bytedance.adsdk.vDE.eV.Zgl.Is(r6, r7)
            goto L_0x0134
        L_0x0130:
            com.bytedance.adsdk.vDE.Eq.vDE.vDE r3 = com.bytedance.adsdk.vDE.eV.rJU.Is(r6, r7, r1)
        L_0x0134:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x013e
            r6.skipValue()
            goto L_0x0134
        L_0x013e:
            r6.endObject()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.Da.Is(android.util.JsonReader, com.bytedance.adsdk.vDE.bTR):com.bytedance.adsdk.vDE.Eq.vDE.Eq");
    }
}
